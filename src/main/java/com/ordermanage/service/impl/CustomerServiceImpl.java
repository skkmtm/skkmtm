package com.ordermanage.service.impl;

import com.ordermanage.entity.Customer;
import com.ordermanage.mapper.CustomerMapper;
import com.ordermanage.service.CustomerService;
import com.ordermanage.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 客户业务实现类
 */
public class CustomerServiceImpl implements CustomerService {
    @Override
    public boolean addCustomer(Customer customer) {
        // 新增默认状态：新增
        customer.setStatus("新增");
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerMapper mapper = session.getMapper(CustomerMapper.class);
            return mapper.insert(customer) > 0;
        }
    }
    @Override
    public int countCustomerByStatus(String status) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerMapper mapper = session.getMapper(CustomerMapper.class);
            return mapper.countByStatus(status);
        }
    }
    @Override
    public List<Customer> getCustomerByNameLike(String name) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerMapper mapper = session.getMapper(CustomerMapper.class);
            // 确保 Mapper 层的 selectByNameLike 方法存在且参数匹配
            return mapper.selectByNameLike(name);
        }
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        // 校验：仅新增状态可修改
        Customer oldCustomer = getCustomerById(customer.getId());
        if (!"新增".equals(oldCustomer.getStatus())) {
            return false;
        }
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerMapper mapper = session.getMapper(CustomerMapper.class);
            return mapper.update(customer) > 0;
        }
    }

    @Override
    public boolean deleteCustomer(Long id) {
        // 校验：仅新增状态可删除
        Customer customer = getCustomerById(id);
        if (!"新增".equals(customer.getStatus())) {
            return false;
        }
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerMapper mapper = session.getMapper(CustomerMapper.class);
            return mapper.deleteById(id) > 0;
        }
    }

    @Override
    public boolean submitCustomer(Long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerMapper mapper = session.getMapper(CustomerMapper.class);
            Customer customer = new Customer();
            customer.setId(id);
            customer.setStatus("提交");
            return mapper.update(customer) > 0;
        }
    }

    @Override
    public boolean cancelCustomer(Long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerMapper mapper = session.getMapper(CustomerMapper.class);
            Customer customer = new Customer();
            customer.setId(id);
            customer.setStatus("新增");
            return mapper.update(customer) > 0;
        }
    }

    @Override
    public boolean approveCustomer(Long id, String status, String remark) {
        // 校验：备注不能为空
        if (remark == null || remark.trim().equals("")) {
            return false;
        }
        // 校验状态：只能是通过/驳回
        if (!"通过".equals(status) && !"驳回".equals(status)) {
            return false;
        }
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerMapper mapper = session.getMapper(CustomerMapper.class);
            return mapper.updateApproveStatus(id, status, remark) > 0;
        }
    }

    @Override
    public List<Customer> queryCustomer(Map<String, Object> condition) {
        // 确保 condition 不为 null，如果为 null 则初始化一个空 Map
        if (condition == null) {
            condition = new HashMap<>();
        }
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerMapper mapper = session.getMapper(CustomerMapper.class);
            return mapper.selectByCondition(condition);
        }
    }

    @Override
    public Customer getCustomerById(Long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerMapper mapper = session.getMapper(CustomerMapper.class);
            return mapper.selectById(id);
        }
    }
}