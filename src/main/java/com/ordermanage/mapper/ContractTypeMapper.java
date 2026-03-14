package com.ordermanage.mapper;

import com.ordermanage.entity.ContractType;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 合同类型字典Mapper
 */
public interface ContractTypeMapper {
    // 新增合同类型
    int insert(ContractType contractType);
    // 修改合同类型
    int update(ContractType contractType);
    // 删除合同类型
    int deleteById(@Param("id") Integer id);
    // 根据ID查询
    ContractType selectById(@Param("id") Integer id);
    // 根据前缀查询（合同编号生成用）
    ContractType selectByPrefix(@Param("prefix") String prefix);
    // 查询所有合同类型（下拉框用）
    List<ContractType> selectAll();
}