package com.lzx.vo;

import lombok.Data;
import java.util.List;

@Data
public class MenuTreeVO {
    private Long id;
    private String name;
    private String href; // 菜单链接
    private String icon; // 菜单图标
    private String description; // 菜单描述
    private Integer level;
    private Long docId; // 关联文档ID
    private Integer sortNum;
    private List<MenuTreeVO> children; // 子菜单
}