package com.ordermanage.mapper;

import com.ordermanage.entity.Contract;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 合同Mapper
 */
public interface ContractMapper {
    // 新增合同
    int insert(Contract contract);
    // 修改合同
    int update(Contract contract);
    // 删除合同
    int deleteById(@Param("id") Long id);
    // 根据ID查询（关联客户/合同类型）
    Contract selectById(@Param("id") Long id);
    // 根据合同编号查询
    Contract selectByContractNo(@Param("contractNo") String contractNo);
    // 多条件查询（支持合同号/名称/客户/状态等）
    List<Contract> selectByCondition(Map<String, Object> condition);
    // 更新审批状态（审核通过/驳回/撤销）
    int updateApproveStatus(@Param("id") Long id, @Param("status") String status, @Param("remark") String remark);
    // 查询当月该类型合同的最大流水号（合同编号生成用）
    Integer selectMaxSerialNo(@Param("prefix") String prefix, @Param("yearMonth") String yearMonth);
    // 统计合同金额（按客户/状态）
    BigDecimal sumAmountByCustomer(@Param("customerId") Long customerId, @Param("status") String status);
    // 欠票查询：关联开票表统计已开票金额
    List<Contract> selectUnInvoiced(Map<String, Object> condition);
    // 根据客户ID查询合同（开票选择合同用）
    List<Contract> selectByCustomerId(@Param("customerId") Long customerId);
}