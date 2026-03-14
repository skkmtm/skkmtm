package com.ordermanage.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerType {
    private Integer id;
    private String typeName;
    private Date createTime;
    private Date updateTime;
}