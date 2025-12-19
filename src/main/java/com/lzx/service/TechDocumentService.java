package com.lzx.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lzx.dto.TechDocumentDTO;
import com.lzx.entity.TechDocument;

import java.util.List;

public interface TechDocumentService extends IService<TechDocument> {

    // 新增文档并关联菜单
    boolean saveAndRelateMenu(TechDocumentDTO documentDto);

    // 关键词检索（核心！标题+内容联合检索）
    List<TechDocument> searchDocument(String keyword);

    // 按标签/分类筛选（辅助功能）
    List<TechDocument> filterByTagOrCategory(String tag, String category);
}
