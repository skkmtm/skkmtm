package com.ordermanage.mapper;

import com.ordermanage.entity.CustomerType;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 客户类型字典Mapper
 */
public interface CustomerTypeMapper {
    // 新增客户类型
    int insert(CustomerType customerType);
    // 修改客户类型
    int update(CustomerType customerType);
    // 删除客户类型
    int deleteById(@Param("id") Integer id);
    // 根据ID查询
    CustomerType selectById(@Param("id") Integer id);
    // 查询所有客户类型（下拉框用）
    List<CustomerType> selectAll();
}