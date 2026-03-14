package com.ordermanage.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contract {
    private Long id;
    private String contractNo;
    private String contractName;
    private Date signDate;
    private Date deliveryDate;
    private Integer typeId;
    private BigDecimal amount;
    private Long customerId;
    private String status;
    private String approveRemark;
    private Date createTime;
    private Date updateTime;
    // 非数据库字段：页面显示
    private String typeName;
    private String customerName;
    private String customerShort;
    // 欠票查询用：已开票金额、未开票金额
    private BigDecimal invoicedAmount;
    private BigDecimal unInvoicedAmount;
}