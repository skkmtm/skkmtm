package com.ordermanage.service;

import com.ordermanage.entity.Customer;

import java.util.List;
import java.util.Map;

/**
 * 客户业务接口
 */
public interface CustomerService {
    // 新增客户入网申请
    boolean addCustomer(Customer customer);
    // 修改客户申请（仅状态为"新增"时可修改）
    boolean updateCustomer(Customer customer);
    // 删除客户申请（仅状态为"新增"时可删除）
    boolean deleteCustomer(Long id);
    // 提交客户申请（状态改为"提交"）
    boolean submitCustomer(Long id);
    // 撤销客户申请（状态改回"新增"）
    boolean cancelCustomer(Long id);
    // 审批客户申请（通过/驳回，必须填备注）
    boolean approveCustomer(Long id, String status, String remark);
    // 多条件查询客户
    List<Customer> queryCustomer(Map<String, Object> condition);
    // 根据ID查询客户
    Customer getCustomerById(Long id);

    int countCustomerByStatus(String status);
    List<Customer> getCustomerByNameLike(String name);
}
