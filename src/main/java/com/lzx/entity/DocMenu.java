package com.lzx.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("doc_menu")
public class DocMenu {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    private Long parentId; // 父级ID
    private Integer level; // 层级：1-4
    private String name; // 菜单名称
    private String href; // 菜单链接
    private String icon; // 菜单图标
    private String description; // 菜单描述
    private Long docId; // 关联文档ID
    private Integer sortNum; // 排序号
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}