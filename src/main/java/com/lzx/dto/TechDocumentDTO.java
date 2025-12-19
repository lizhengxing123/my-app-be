package com.lzx.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TechDocumentDTO {
    private Long id;
    private String title;
    private String content; // MD原始内容
    private String tags; // 标签，逗号分隔（如：Java,MySQL）
    private String category; // 分类
    private Long menuId; // 关联菜单ID
}
