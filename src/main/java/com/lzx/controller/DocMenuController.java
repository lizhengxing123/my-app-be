package com.lzx.controller;

import com.lzx.entity.DocMenu;
import com.lzx.result.Result;
import com.lzx.service.DocMenuService;
import com.lzx.vo.MenuTreeVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文档菜单
 */
@RestController
@RequestMapping("/menus")
public class DocMenuController {

    @Autowired
    private DocMenuService menuService;

    /**
     * 获取完整菜单树形结构
     *
     * @return 菜单树形列表
     */
    @GetMapping("/tree")
    public Result<List<MenuTreeVO>> getMenuTree(Integer startLevel, Integer endLevel, Long parentId) {
        List<MenuTreeVO> tree = menuService.buildMenuTree(startLevel, endLevel, parentId);
        return Result.ok("查询成功", tree);
    }

    /**
     * 获取所有菜单列表
     *
     * @return 菜单列表
     */
    @GetMapping("/list")
    public Result<List<DocMenu>> getMenuList() {
        List<DocMenu> tree = menuService.list();
        return Result.ok("查询成功", tree);
    }

    /**
     * 新增菜单
     *
     * @param menu 菜单项
     * @return 成功信息
     */
    @PostMapping
    public Result<?> addMenu(@RequestBody DocMenu menu) {
        boolean success = menuService.addMenu(menu);
        return success ? Result.ok("新增成功") : Result.error("新增失败");
    }

    /**
     * 修改菜单
     *
     * @param menu 菜单项
     * @return 成功信息
     */
    @PutMapping
    public Result<?> updateMenu(@RequestBody DocMenu menu) {
        boolean success = menuService.updateById(menu);
        return success ? Result.ok("修改成功") : Result.error("修改失败");
    }

    /**
     * 删除菜单（并删除子菜单）
     *
     * @param id 菜单 ID
     * @return 成功信息
     */
    @DeleteMapping("/{id}")
    public Result<?> deleteMenu(@PathVariable Long id) {
        boolean success = menuService.deleteMenu(id);
        return success ? Result.ok("删除成功") : Result.error("删除失败");
    }
}