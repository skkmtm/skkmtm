package com.ordermanage.service;

import com.ordermanage.entity.Contract;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface ContractService {
    // 新增合同（自动生成编号）
    boolean addContract(Contract contract);
    // 修改合同（仅新增状态）
    boolean updateContract(Contract contract);
    // 删除合同（仅新增状态）
    boolean deleteContract(Long id);
    // 提交合同审批
    boolean submitContract(Long id);
    // 审批合同（通过/驳回）
    boolean approveContract(Long id, String status, String remark);
    // 撤销合同
    boolean cancelContract(Long id);
    // 根据ID查询
    Contract getContractById(Long id);
    // 根据合同编号查询
    Contract getContractByNo(String contractNo);
    // 根据客户ID查询（已通过）
    List<Contract> getContractByCustomerId(Long customerId);
    // 多条件查询
    List<Contract> queryContract(Map<String, Object> condition);
    // 欠票查询
    List<Contract> queryUnInvoiced(Map<String, Object> condition);
    // 统计合同金额
    BigDecimal sumContractAmount(Long customerId, String status);
}