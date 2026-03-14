package com.ordermanage.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Industry {
    private Integer id;
    private String industryName;
    private Date createTime;
    private Date updateTime;
}