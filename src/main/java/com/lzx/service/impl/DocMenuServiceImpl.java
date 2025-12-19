package com.lzx.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lzx.entity.DocMenu;
import com.lzx.mapper.DocMenuMapper;
import com.lzx.service.DocMenuService;
import com.lzx.vo.MenuTreeVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DocMenuServiceImpl extends ServiceImpl<DocMenuMapper, DocMenu> implements DocMenuService {

    @Autowired
    private DocMenuMapper menuMapper;

    private static final Integer MAX_LEVEL = 4;


    // 重载方法1：兼容原有调用（默认查1-4级、parentId=0的完整树）
    public List<MenuTreeVO> buildMenuTree() {
        return buildMenuTree(1, 4);
    }

    // 重载方法2：兼容原有「指定层级」调用（默认parentId=0）
    public List<MenuTreeVO> buildMenuTree(Integer startLevel, Integer endLevel) {
        return buildMenuTree(startLevel, endLevel, 0L);
    }

    /**
     * 构建完整的树形菜单
     *
     * @param startLevel 开始的层级，默认 1
     * @param endLevel   结束的层级， 默认 4
     * @param parentId   父节点ID，默认 0（查询所有1级大类）
     * @return 树形菜单
     */
    public List<MenuTreeVO> buildMenuTree(Integer startLevel, Integer endLevel, Long parentId) {
        // 1. 参数校验：层级合法 + parentId非空
        validateLevelParams(startLevel, endLevel);
        parentId = parentId == null ? 0L : parentId; // 兜底：若传入null则设为0

        // 2. 动态查询根节点（核心改造点）
        List<DocMenu> rootMenus = queryRootMenus(startLevel, parentId);

        List<MenuTreeVO> treeVOList = new ArrayList<>();
        // 3. 通用方法构建根节点
        for (DocMenu rootMenu : rootMenus) {
            treeVOList.add(buildNode(rootMenu, startLevel, endLevel));
        }
        return treeVOList;
    }

    // 通用节点构建方法（无改动）
    private MenuTreeVO buildNode(DocMenu menu, int currentLevel, int endLevel) {
        MenuTreeVO nodeVO = BeanUtil.toBean(menu, MenuTreeVO.class);
        if (currentLevel < endLevel) {
            nodeVO.setChildren(buildChildNodes(menu.getId(), currentLevel + 1, endLevel));
        }
        return nodeVO;
    }

    // 子节点批量构建（无改动）
    private List<MenuTreeVO> buildChildNodes(Long parentId, int currentLevel, int endLevel) {
        List<DocMenu> childMenus = menuMapper.selectByParentId(parentId);
        List<MenuTreeVO> childVOList = new ArrayList<>();
        for (DocMenu childMenu : childMenus) {
            childVOList.add(buildNode(childMenu, currentLevel, endLevel));
        }
        return childVOList;
    }

    // 动态查询根节点：区分parentId=0和parentId≠0的场景
    private List<DocMenu> queryRootMenus(Integer startLevel, Long parentId) {
        List<DocMenu> rootMenus;
        if (parentId == 0L) {
            // 场景1：parentId=0 → 查指定startLevel的所有菜单（原有逻辑）
            rootMenus = menuMapper.selectByLevel(startLevel);
        } else {
            // 场景2：parentId≠0 → 查该父节点下的子菜单，且校验层级匹配
            DocMenu parentMenu = menuMapper.selectById(parentId);
            if (parentMenu == null) {
                throw new RuntimeException("父节点ID不存在：" + parentId);
            }
            // 校验：父节点层级必须 = startLevel - 1（比如startLevel=2，父节点必须是1级）
            if (parentMenu.getLevel() != startLevel - 1) {
                throw new RuntimeException(
                        String.format("父节点层级[%d]与开始层级[%d]不匹配（需满足父层级=开始层级-1）",
                                parentMenu.getLevel(), startLevel)
                );
            }
            // 查询该父节点下的子菜单（即startLevel层级的菜单）
            rootMenus = menuMapper.selectByParentId(parentId);
        }
        return rootMenus;
    }

    // 层级参数校验工具方法
    private void validateLevelParams(Integer startLevel, Integer endLevel) {
        if (startLevel == null || endLevel == null) {
            throw new RuntimeException("开始层级和结束层级不能为空");
        }
        if (startLevel < 1 || endLevel > 4) {
            throw new RuntimeException("层级范围超出限制（仅支持1-4级）");
        }
        if (startLevel > endLevel) {
            throw new RuntimeException("开始层级不能大于结束层级");
        }
    }

    // 新增菜单（支持所有层级）
    public boolean addMenu(DocMenu menu) {
        // 校验：父级必须存在（除了1级大类）
        if (menu.getLevel() > 1) {
            DocMenu parentMenu = menuMapper.selectById(menu.getParentId());
            if (parentMenu == null || parentMenu.getLevel() != menu.getLevel() - 1) {
                throw new RuntimeException("父级菜单不存在或层级不匹配");
            }
        }
        return menuMapper.insert(menu) > 0;
    }

    // 删除菜单（递归删除子菜单，避免孤儿数据）
    public boolean deleteMenu(Long id) {
        // 1. 查询所有子菜单（递归查询所有层级的子项）
        List<Long> childIds = new ArrayList<>();
        findAllChildIds(id, childIds);
        // 2. 批量删除当前菜单+所有子菜单
        QueryWrapper<DocMenu> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("id", id).or().in("parent_id", childIds);
        return menuMapper.delete(queryWrapper) > 0;
    }

    // 递归查询所有子菜单ID
    private void findAllChildIds(Long parentId, List<Long> childIds) {
        List<DocMenu> childMenus = menuMapper.selectByParentId(parentId);
        for (DocMenu child : childMenus) {
            childIds.add(child.getId());
            findAllChildIds(child.getId(), childIds); // 递归查询子子菜单
        }
    }
}
