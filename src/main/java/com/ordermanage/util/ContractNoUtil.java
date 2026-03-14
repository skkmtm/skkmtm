package com.ordermanage.util;

import com.ordermanage.mapper.ContractMapper;
import org.apache.log4j.Logger;
import org.apache.ibatis.session.SqlSession;

/**
 * 合同编号生成工具类
 * 生成规则：前缀 + 年份(4) + 月份(2) + 3位流水号（不足补0）
 * 示例：C202412001（C=产品销售合同，2024年12月，第1个合同）
 */
public class ContractNoUtil {
    private static final Logger logger = Logger.getLogger(ContractNoUtil.class);
    // 流水号位数（固定3位）
    private static final int SERIAL_NUMBER_LENGTH = 3;

    /**
     * 生成合同编号
     * @param prefix 合同类型前缀（如C、J、X等）
     * @return 完整合同编号
     */
    public static String generateContractNo(String prefix) {
        // 1. 获取当前年月（yyyyMM）
        String yearMonth = DateUtil.getCurrentYearMonth();
        // 2. 查询当月该类型合同的最大流水号
        int maxSerialNo = getMaxSerialNo(prefix, yearMonth);
        // 3. 新流水号 = 最大流水号 + 1（初始为1）
        int newSerialNo = maxSerialNo + 1;
        // 4. 流水号补0（3位）
        String serialNoStr = String.format("%0" + SERIAL_NUMBER_LENGTH + "d", newSerialNo);
        // 5. 拼接合同编号
        String contractNo = prefix + yearMonth + serialNoStr;
        logger.info("生成合同编号：" + contractNo);
        return contractNo;
    }

    /**
     * 查询当月该类型合同的最大流水号
     */
    private static int getMaxSerialNo(String prefix, String yearMonth) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession(true);
            ContractMapper contractMapper = session.getMapper(ContractMapper.class);
            // 调用Mapper查询最大流水号（需在ContractMapper中实现该方法）
            Integer maxSerialNo = contractMapper.selectMaxSerialNo(prefix, yearMonth);
            // 若没有数据，返回0
            return maxSerialNo == null ? 0 : maxSerialNo;
        } catch (Exception e) {
            logger.error("查询合同最大流水号失败：", e);
            throw new RuntimeException("合同编号生成失败");
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
}