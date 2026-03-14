package com.ordermanage.mapper;

import com.ordermanage.entity.Customer;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 客户Mapper
 */
public interface CustomerMapper {
    // 新增客户
    int insert(Customer customer);
    // 修改客户
    int update(Customer customer);
    // 删除客户
    int deleteById(@Param("id") Long id);
    // 根据ID查询（关联行业/客户类型）
    Customer selectById(@Param("id") Long id);
    // 根据名称模糊查询（合同选择客户用）
    List<Customer> selectByNameLike(@Param("name") String name);
    // 多条件查询（支持名称/简称/行业/类型等）
    List<Customer> selectByCondition(Map<String, Object> condition);
    // 更新审批状态（通过/驳回）
    int updateApproveStatus(@Param("id") Long id, @Param("status") String status, @Param("remark") String remark);
    // 统计客户数量（按状态）
    int countByStatus(@Param("status") String status);
    // src/main/java/com/ordermanage/mapper/CustomerMapper.java
}