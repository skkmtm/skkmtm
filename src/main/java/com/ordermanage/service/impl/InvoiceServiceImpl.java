package com.ordermanage.service.impl;

import com.ordermanage.entity.Contract;
import com.ordermanage.entity.Invoice;
import com.ordermanage.mapper.InvoiceMapper;
import com.ordermanage.service.ContractService;
import com.ordermanage.service.InvoiceService;
import com.ordermanage.util.MyBatisUtil;
import com.ordermanage.util.ValidateUtil;
import org.apache.ibatis.session.SqlSession;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class InvoiceServiceImpl implements InvoiceService {
    private ContractService contractService = new ContractServiceImpl();

    @Override
    public boolean addInvoice(Invoice invoice) {
        // 校验
        if (ValidateUtil.isEmpty(invoice.getContractNo()) ||
                !ValidateUtil.isAmountPositive(invoice.getInvoiceAmount()) ||
                ValidateUtil.isEmpty(invoice.getInvoiceType())) {
            return false;
        }
        // 校验开票金额 ≤ 剩余可开票金额
        Contract contract = contractService.getContractByNo(invoice.getContractNo());
        BigDecimal sumAmount = sumInvoiceAmount(invoice.getContractNo());
        BigDecimal remainAmount = contract.getAmount().subtract(sumAmount);
        if (!ValidateUtil.isInvoiceAmountValid(invoice.getInvoiceAmount(), remainAmount)) {
            return false;
        }
        invoice.setStatus("待提交");

        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            InvoiceMapper mapper = session.getMapper(InvoiceMapper.class);
            return mapper.insert(invoice) > 0;
        }
    }

    @Override
    public boolean updateInvoice(Invoice invoice) {
        Invoice old = getInvoiceById(invoice.getId());
        if (old == null || !"待提交".equals(old.getStatus())) {
            return false;
        }
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            InvoiceMapper mapper = session.getMapper(InvoiceMapper.class);
            return mapper.update(invoice) > 0;
        }
    }

    @Override
    public boolean deleteInvoice(Long id) {
        Invoice invoice = getInvoiceById(id);
        if (invoice == null || !"待提交".equals(invoice.getStatus())) {
            return false;
        }
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            InvoiceMapper mapper = session.getMapper(InvoiceMapper.class);
            return mapper.deleteById(id) > 0;
        }
    }

    @Override
    public boolean submitInvoice(Long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            InvoiceMapper mapper = session.getMapper(InvoiceMapper.class);
            return mapper.updateStatus(id, "已提交") > 0;
        }
    }

    @Override
    public boolean cancelInvoice(Long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            InvoiceMapper mapper = session.getMapper(InvoiceMapper.class);
            return mapper.updateStatus(id, "已撤销") > 0;
        }
    }

    @Override
    public Invoice getInvoiceById(Long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            InvoiceMapper mapper = session.getMapper(InvoiceMapper.class);
            return mapper.selectById(id);
        }
    }

    @Override
    public List<Invoice> getInvoiceByContractNo(String contractNo) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            InvoiceMapper mapper = session.getMapper(InvoiceMapper.class);
            return mapper.selectByContractNo(contractNo);
        }
    }

    @Override
    public List<Invoice> queryInvoice(Map<String, Object> condition) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            InvoiceMapper mapper = session.getMapper(InvoiceMapper.class);
            return mapper.selectByCondition(condition);
        }
    }

    @Override
    public BigDecimal sumInvoiceAmount(String contractNo) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            InvoiceMapper mapper = session.getMapper(InvoiceMapper.class);
            return mapper.sumAmountByContractNo(contractNo);
        }
    }

    @Override
    public BigDecimal sumInvoiceAmountByCustomer(Long customerId, String startDate, String endDate) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            InvoiceMapper mapper = session.getMapper(InvoiceMapper.class);
            return mapper.sumAmountByCustomer(customerId, startDate, endDate);
        }
    }
}