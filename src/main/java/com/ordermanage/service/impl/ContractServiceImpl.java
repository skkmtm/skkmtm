package com.ordermanage.service.impl;

import com.ordermanage.entity.Contract;
import com.ordermanage.entity.ContractType;
import com.ordermanage.mapper.ContractMapper;
import com.ordermanage.service.ContractService;
import com.ordermanage.service.ContractTypeService;
import com.ordermanage.util.ContractNoUtil;
import com.ordermanage.util.MyBatisUtil;
import com.ordermanage.util.ValidateUtil;
import org.apache.ibatis.session.SqlSession;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class ContractServiceImpl implements ContractService {
    private ContractTypeService contractTypeService = new ContractTypeServiceImpl();

    @Override
    public boolean addContract(Contract contract) {
        // 校验必填项
        if (ValidateUtil.isEmpty(contract.getContractName()) ||
                contract.getSignDate() == null ||
                contract.getDeliveryDate() == null ||
                contract.getTypeId() == null ||
                !ValidateUtil.isAmountPositive(contract.getAmount()) ||
                contract.getCustomerId() == null) {
            return false;
        }
        // 生成合同编号
        ContractType type = contractTypeService.getContractTypeById(contract.getTypeId());
        String contractNo = ContractNoUtil.generateContractNo(type.getPrefix());
        contract.setContractNo(contractNo);
        contract.setStatus("新增");

        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractMapper mapper = session.getMapper(ContractMapper.class);
            return mapper.insert(contract) > 0;
        }
    }

    @Override
    public boolean updateContract(Contract contract) {
        Contract old = getContractById(contract.getId());
        if (old == null || !"新增".equals(old.getStatus())) {
            return false;
        }
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractMapper mapper = session.getMapper(ContractMapper.class);
            return mapper.update(contract) > 0;
        }
    }

    @Override
    public boolean deleteContract(Long id) {
        Contract contract = getContractById(id);
        if (contract == null || !"新增".equals(contract.getStatus())) {
            return false;
        }
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractMapper mapper = session.getMapper(ContractMapper.class);
            return mapper.deleteById(id) > 0;
        }
    }

    @Override
    public boolean submitContract(Long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractMapper mapper = session.getMapper(ContractMapper.class);
            return mapper.updateApproveStatus(id, "待审核", "") > 0;
        }
    }

    @Override
    public boolean approveContract(Long id, String status, String remark) {
        if (ValidateUtil.isEmpty(remark) || (!"审核通过".equals(status) && !"驳回".equals(status))) {
            return false;
        }
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractMapper mapper = session.getMapper(ContractMapper.class);
            return mapper.updateApproveStatus(id, status, remark) > 0;
        }
    }

    @Override
    public boolean cancelContract(Long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractMapper mapper = session.getMapper(ContractMapper.class);
            return mapper.updateApproveStatus(id, "新增", "") > 0;
        }
    }

    @Override
    public Contract getContractById(Long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractMapper mapper = session.getMapper(ContractMapper.class);
            return mapper.selectById(id);
        }
    }

    @Override
    public Contract getContractByNo(String contractNo) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractMapper mapper = session.getMapper(ContractMapper.class);
            return mapper.selectByContractNo(contractNo);
        }
    }

    @Override
    public List<Contract> getContractByCustomerId(Long customerId) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractMapper mapper = session.getMapper(ContractMapper.class);
            return mapper.selectByCustomerId(customerId);
        }
    }

    @Override
    public List<Contract> queryContract(Map<String, Object> condition) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractMapper mapper = session.getMapper(ContractMapper.class);
            return mapper.selectByCondition(condition);
        }
    }

    @Override
    public List<Contract> queryUnInvoiced(Map<String, Object> condition) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractMapper mapper = session.getMapper(ContractMapper.class);
            return mapper.selectUnInvoiced(condition);
        }
    }

    @Override
    public BigDecimal sumContractAmount(Long customerId, String status) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            ContractMapper mapper = session.getMapper(ContractMapper.class);
            return mapper.sumAmountByCustomer(customerId, status);
        }
    }
}