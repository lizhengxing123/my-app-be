package com.lzx.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@TableName("tech_document")
public class TechDocument {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    private String title;
    private String content; // MD原始内容
    private String tags; // 标签，逗号分隔（如：Java,MySQL）
    private String category; // 分类
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}