package com.lzx.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lzx.entity.TechDocument;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TechDocumentMapper extends BaseMapper<TechDocument> {
    // 无需额外写方法，MyBatis-Plus 已提供 CRUD 接口
}