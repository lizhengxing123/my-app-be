package com.lzx.controller;

import com.lzx.dto.TechDocumentDTO;
import com.lzx.entity.TechDocument;
import com.lzx.service.TechDocumentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.lzx.result.Result;

import java.util.List;

/**
 * 技术文档
 */
@Slf4j
@RestController
@RequestMapping("/tech-documents")
public class TechDocumentController {

    @Autowired
    private TechDocumentService documentService;

    /**
     * 新增文档
     *
     * @param document 文档对象
     * @return 新增结果
     */
    @PostMapping
    public Result<?> add(@RequestBody TechDocument document) {
        boolean success = documentService.save(document);
        return success ? Result.ok("新增成功") : Result.error("新增失败");
    }

    /**
     * 新增文档并关联菜单
     *
     * @param documentDto 文档对象
     * @return 新增结果
     */
    @PostMapping("/with-menu")
    public Result<?> addWithMenu(@RequestBody TechDocumentDTO documentDto) {
        boolean success = documentService.saveAndRelateMenu(documentDto);
        return success ? Result.ok("新增成功") : Result.error("新增失败");
    }

    /**
     * 修改文档
     *
     * @param document 文档对象
     * @return 修改结果
     */
    @PutMapping
    public Result<?> update(@RequestBody TechDocument document) {
        boolean success = documentService.updateById(document);
        return success ? Result.ok("修改成功") : Result.error("修改失败");
    }

    /**
     * 删除文档
     *
     * @param id 文档ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        boolean success = documentService.removeById(id);
        return success ? Result.ok("删除成功") : Result.error("删除失败");
    }

    /**
     * 查看文档详情
     *
     * @param id 文档ID
     * @return 文档详情
     */
    @GetMapping("/{id}")
    public Result<TechDocument> getById(@PathVariable Long id) {
        TechDocument document = documentService.getById(id);
        return document != null ? Result.ok("查询成功", document) : Result.error("文档不存在");
    }

    /**
     * 关键词检索文档（如：/api/document/search?keyword=SpringBoot拦截器）
     *
     * @param keyword 检索关键词
     * @return 检索结果
     */
    @GetMapping("/search")
    public Result<List<TechDocument>> search(@RequestParam String keyword) {
        List<TechDocument> list = documentService.searchDocument(keyword);
        return Result.ok("查询成功", list);
    }

    /**
     * 按标签/分类筛选文档（如：/api/document/filter?tag=Java&category=后端）
     *
     * @param tag      标签
     * @param category 分类
     * @return 筛选结果
     */
    @GetMapping("/filter")
    public Result<List<TechDocument>> filter(
            @RequestParam(required = false) String tag,
            @RequestParam(required = false) String category) {
        List<TechDocument> list = documentService.filterByTagOrCategory(tag, category);
        return Result.ok("查询成功", list);
    }
}