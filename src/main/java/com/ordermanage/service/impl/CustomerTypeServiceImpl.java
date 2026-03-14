
package com.ordermanage.service.impl;

import com.ordermanage.entity.CustomerType;
import com.ordermanage.mapper.CustomerTypeMapper;
import com.ordermanage.service.CustomerTypeService;
import com.ordermanage.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;
import java.util.List;

public class CustomerTypeServiceImpl implements CustomerTypeService {
    @Override
    public boolean addCustomerType(CustomerType customerType) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerTypeMapper mapper = session.getMapper(CustomerTypeMapper.class);
            return mapper.insert(customerType) > 0;
        }
    }

    @Override
    public boolean updateCustomerType(CustomerType customerType) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerTypeMapper mapper = session.getMapper(CustomerTypeMapper.class);
            return mapper.update(customerType) > 0;
        }
    }

    @Override
    public boolean deleteCustomerType(Integer id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerTypeMapper mapper = session.getMapper(CustomerTypeMapper.class);
            return mapper.deleteById(id) > 0;
        }
    }

    @Override
    public CustomerType getCustomerTypeById(Integer id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerTypeMapper mapper = session.getMapper(CustomerTypeMapper.class);
            return mapper.selectById(id);
        }
    }

    @Override
    public List<CustomerType> getAllCustomerTypes() {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            CustomerTypeMapper mapper = session.getMapper(CustomerTypeMapper.class);
            return mapper.selectAll();
        }
    }
}