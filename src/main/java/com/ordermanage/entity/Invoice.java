package com.ordermanage.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Invoice {
    private Long id;
    private String contractNo;
    private BigDecimal invoiceAmount;
    private String invoiceType;
    private String invoiceContent;
    private String status;
    private Date createTime;
    private Date updateTime;
    // 非数据库字段：页面显示
    private String contractName;
    private String customerName;
}