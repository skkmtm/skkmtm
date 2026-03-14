
package com.ordermanage.service;

import com.ordermanage.entity.ContractType;
import java.util.List;

public interface ContractTypeService {
    // 新增合同类型
    boolean addContractType(ContractType contractType);
    // 修改合同类型
    boolean updateContractType(ContractType contractType);
    // 删除合同类型
    boolean deleteContractType(Integer id);
    // 根据ID查询
    ContractType getContractTypeById(Integer id);
    // 根据前缀查询
    ContractType getContractTypeByPrefix(String prefix);
    // 查询所有合同类型
    List<ContractType> getAllContractTypes();
}