package com.ordermanage.service;

import com.ordermanage.entity.Industry;
import java.util.List;

public interface IndustryService {
    // 新增行业
    boolean addIndustry(Industry industry);
    // 修改行业
    boolean updateIndustry(Industry industry);
    // 删除行业
    boolean deleteIndustry(Integer id);
    // 根据ID查询
    Industry getIndustryById(Integer id);
    // 查询所有行业
    List<Industry> getAllIndustries();
}