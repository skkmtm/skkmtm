package com.ordermanage.mapper;

import com.ordermanage.entity.Industry;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 行业字典Mapper
 */
public interface IndustryMapper {
    // 新增行业
    int insert(Industry industry);
    // 修改行业
    int update(Industry industry);
    // 删除行业
    int deleteById(@Param("id") Integer id);
    // 根据ID查询
    Industry selectById(@Param("id") Integer id);
    // 查询所有行业（下拉框用）
    List<Industry> selectAll();
}