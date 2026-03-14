package com.ordermanage.util;

import org.apache.log4j.Logger;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * 日期工具类
 * 功能：
 * 1. 日期格式化/解析
 * 2. 获取当月第一天/最后一天
 * 3. 获取年份/月份（字符串格式）
 */
public class DateUtil {
    private static final Logger logger = Logger.getLogger(DateUtil.class);
    // 常用日期格式
    public static final String FORMAT_DATE = "yyyy-MM-dd";
    public static final String FORMAT_DATETIME = "yyyy-MM-dd HH:mm:ss";
    public static final String FORMAT_YEAR_MONTH = "yyyyMM"; // 合同编号用：202412

    /**
     * 日期转字符串（自定义格式）
     */
    public static String format(Date date, String pattern) {
        if (date == null) {
            return "";
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(pattern);
            return sdf.format(date);
        } catch (Exception e) {
            logger.error("日期格式化失败：", e);
            return "";
        }
    }

    /**
     * 字符串转日期（自定义格式）
     */
    public static Date parse(String dateStr, String pattern) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(pattern);
            return sdf.parse(dateStr);
        } catch (ParseException e) {
            logger.error("日期解析失败：", e);
            throw new RuntimeException("日期格式错误，请输入：" + pattern + " 格式的日期");
        }
    }

    /**
     * 获取当前年月（yyyyMM格式，如202412）
     */
    public static String getCurrentYearMonth() {
        return format(new Date(), FORMAT_YEAR_MONTH);
    }

    /**
     * 获取当月第一天
     */
    public static Date getFirstDayOfMonth() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /**
     * 获取当月最后一天
     */
    public static Date getLastDayOfMonth() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
        return cal.getTime();
    }

    /**
     * 获取年份（4位）
     */
    public static String getYear(Date date) {
        return format(date, "yyyy");
    }

    /**
     * 获取月份（2位，补0）
     */
    public static String getMonth(Date date) {
        return format(date, "MM");
    }
}