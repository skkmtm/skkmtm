package com.ordermanage.service.impl;

import com.ordermanage.entity.Industry;
import com.ordermanage.mapper.IndustryMapper;
import com.ordermanage.service.IndustryService;
import com.ordermanage.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;
import java.util.List;

public class IndustryServiceImpl implements IndustryService {
    @Override
    public boolean addIndustry(Industry industry) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            IndustryMapper mapper = session.getMapper(IndustryMapper.class);
            return mapper.insert(industry) > 0;
        }
    }

    @Override
    public boolean updateIndustry(Industry industry) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            IndustryMapper mapper = session.getMapper(IndustryMapper.class);
            return mapper.update(industry) > 0;
        }
    }

    @Override
    public boolean deleteIndustry(Integer id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            IndustryMapper mapper = session.getMapper(IndustryMapper.class);
            return mapper.deleteById(id) > 0;
        }
    }

    @Override
    public Industry getIndustryById(Integer id) {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            IndustryMapper mapper = session.getMapper(IndustryMapper.class);
            return mapper.selectById(id);
        }
    }

    @Override
    public List<Industry> getAllIndustries() {
        try (SqlSession session = MyBatisUtil.getSqlSession(true)) {
            IndustryMapper mapper = session.getMapper(IndustryMapper.class);
            return mapper.selectAll();
        }
    }
}