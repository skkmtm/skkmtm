
package com.ordermanage.service;

import com.ordermanage.entity.CustomerType;
import java.util.List;

public interface CustomerTypeService {
    // 新增客户类型
    boolean addCustomerType(CustomerType customerType);
    // 修改客户类型
    boolean updateCustomerType(CustomerType customerType);
    // 删除客户类型
    boolean deleteCustomerType(Integer id);
    // 根据ID查询
    CustomerType getCustomerTypeById(Integer id);
    // 查询所有客户类型
    List<CustomerType> getAllCustomerTypes();
}