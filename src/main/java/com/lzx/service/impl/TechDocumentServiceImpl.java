package com.lzx.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lzx.dto.TechDocumentDTO;
import com.lzx.entity.DocMenu;
import com.lzx.entity.TechDocument;
import com.lzx.mapper.DocMenuMapper;
import com.lzx.mapper.TechDocumentMapper;
import com.lzx.service.TechDocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TechDocumentServiceImpl extends ServiceImpl<TechDocumentMapper, TechDocument> implements TechDocumentService {

    @Autowired
    private TechDocumentMapper documentMapper;
    @Autowired
    private DocMenuMapper menuMapper;

    // 新增文档，并关联菜单
    public boolean saveAndRelateMenu(TechDocumentDTO documentDto) {
        TechDocument document = BeanUtil.toBean(documentDto, TechDocument.class);
        // 判断是否有 ID
        boolean flag = document.getId() == null;
        // 新增或更新文档
        boolean isSaved = documentMapper.insertOrUpdate(document);
        if (isSaved && flag) {
            // 只有新增的才需要关联菜单
            DocMenu menu = menuMapper.selectById(documentDto.getMenuId());
            if (menu != null) {
                menu.setDocId(document.getId());
                menuMapper.updateById(menu);
            }
        }
        return isSaved;
    }

    // 关键词检索（核心！标题+内容联合检索）
    public List<TechDocument> searchDocument(String keyword) {
        QueryWrapper<TechDocument> queryWrapper = new QueryWrapper<>();
        // MySQL 全文检索语法：MATCH(字段1,字段2) AGAINST(关键词 IN BOOLEAN MODE)
        // IN BOOLEAN MODE 支持逻辑运算符（如 +必须包含，-排除，*模糊匹配）
        queryWrapper.apply("MATCH(title, content) AGAINST ({0} IN BOOLEAN MODE)", "'" + keyword + "'");
        // 可选：按更新时间倒序（最新文档在前）
        queryWrapper.orderByDesc("update_time");
        return documentMapper.selectList(queryWrapper);
    }

    // 按标签/分类筛选（辅助功能）
    public List<TechDocument> filterByTagOrCategory(String tag, String category) {
        QueryWrapper<TechDocument> queryWrapper = new QueryWrapper<>();
        if (tag != null && !tag.isEmpty()) {
            queryWrapper.like("tags", tag); // 标签模糊匹配（如包含 Java 就命中）
        }
        if (category != null && !category.isEmpty()) {
            queryWrapper.eq("category", category); // 分类精确匹配
        }
        queryWrapper.orderByDesc("update_time");
        return documentMapper.selectList(queryWrapper);
    }
}
