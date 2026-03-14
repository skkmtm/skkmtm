package com.ordermanage.service;
import com.ordermanage.entity.Invoice;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface InvoiceService {
    // 新增开票记录
    boolean addInvoice(Invoice invoice);
    // 修改开票记录（仅待提交）
    boolean updateInvoice(Invoice invoice);
    // 删除开票记录（仅待提交）
    boolean deleteInvoice(Long id);
    // 提交开票
    boolean submitInvoice(Long id);
    // 撤销开票
    boolean cancelInvoice(Long id);
    // 根据ID查询
    Invoice getInvoiceById(Long id);
    // 根据合同编号查询
    List<Invoice> getInvoiceByContractNo(String contractNo);
    // 多条件查询
    List<Invoice> queryInvoice(Map<String, Object> condition);
    // 统计合同累计开票金额
    BigDecimal sumInvoiceAmount(String contractNo);
    // 统计客户开票金额
    BigDecimal sumInvoiceAmountByCustomer(Long customerId, String startDate, String endDate);
}