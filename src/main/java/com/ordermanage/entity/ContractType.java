package com.ordermanage.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractType {
    private Integer id;
    private String typeName;
    private String prefix;
    private Date createTime;
    private Date updateTime;
}