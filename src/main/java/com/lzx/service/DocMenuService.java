package com.lzx.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lzx.entity.DocMenu;
import com.lzx.vo.MenuTreeVO;

import java.util.List;

public interface DocMenuService extends IService<DocMenu> {
    // 构建完整的四级菜单树形结构（前端渲染用）
    List<MenuTreeVO> buildMenuTree(Integer startLevel, Integer endLevel, Long parentId);

    // 新增菜单（支持所有层级）
    boolean addMenu(DocMenu menu);

    // 删除菜单（递归删除子菜单，避免孤儿数据）
    boolean deleteMenu(Long id);
}