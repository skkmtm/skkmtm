
package com.ordermanage.service.impl;

import com.ordermanage.entity.ContractType;
import com.ordermanage.mapper.ContractTypeMapper;
import com.ordermanage.service.ContractTypeService;
import com.ordermanage.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;
import java.util.List;

public class ContractTypeServiceImpl implements ContractTypeService {
    @Override
    public boolean addContractType(ContractType contractType) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractTypeMapper mapper = session.getMapper(ContractTypeMapper.class);
            return mapper.insert(contractType) > 0;
        }
    }

    @Override
    public boolean updateContractType(ContractType contractType) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractTypeMapper mapper = session.getMapper(ContractTypeMapper.class);
            return mapper.update(contractType) > 0;
        }
    }

    @Override
    public boolean deleteContractType(Integer id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractTypeMapper mapper = session.getMapper(ContractTypeMapper.class);
            return mapper.deleteById(id) > 0;
        }
    }

    @Override
    public ContractType getContractTypeById(Integer id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractTypeMapper mapper = session.getMapper(ContractTypeMapper.class);
            return mapper.selectById(id);
        }
    }

    @Override
    public ContractType getContractTypeByPrefix(String prefix) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractTypeMapper mapper = session.getMapper(ContractTypeMapper.class);
            return mapper.selectByPrefix(prefix);
        }
    }

    @Override
    public List<ContractType> getAllContractTypes() {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractTypeMapper mapper = session.getMapper(ContractTypeMapper.class);
            return mapper.selectAll();
        }
    }
}