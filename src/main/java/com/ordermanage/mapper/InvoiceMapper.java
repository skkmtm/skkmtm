package com.ordermanage.mapper;

import com.ordermanage.entity.Invoice;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 开票Mapper
 */
public interface InvoiceMapper {
    // 新增开票记录
    int insert(Invoice invoice);
    // 修改开票记录
    int update(Invoice invoice);
    // 删除开票记录
    int deleteById(@Param("id") Long id);
    // 根据ID查询
    Invoice selectById(@Param("id") Long id);
    // 根据合同编号查询开票记录
    List<Invoice> selectByContractNo(@Param("contractNo") String contractNo);
    // 多条件查询（支持合同号/客户/开票类型/状态等）
    List<Invoice> selectByCondition(Map<String, Object> condition);
    // 更新开票状态（已提交/已撤销）
    int updateStatus(@Param("id") Long id, @Param("status") String status);
    // 统计合同累计开票金额
    BigDecimal sumAmountByContractNo(@Param("contractNo") String contractNo);
    // 统计开票金额（按客户/时间段）
    BigDecimal sumAmountByCustomer(@Param("customerId") Long customerId,
                                   @Param("startDate") String startDate,
                                   @Param("endDate") String endDate);
}