package com.ordermanage.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    private Long id;
    private String customerName;
    private String customerShort;
    private Integer industryId;
    private Integer typeId;
    private String linkman;
    private String phone;
    private String address;
    private String status;
    private String approveRemark;
    private Date createTime;
    private Date updateTime;
    // 非数据库字段：用于页面显示行业/类型名称
    private String industryName;
    private String typeName;
}