package com.lzx.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lzx.entity.DocMenu;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DocMenuMapper extends BaseMapper<DocMenu> {
    // 自定义方法：根据父级ID查询子菜单（用于构建层级结构）
    List<DocMenu> selectByParentId(Long parentId);
    
    // 自定义方法：根据层级查询所有菜单（如查询所有1级大类）
    List<DocMenu> selectByLevel(Integer level);
}