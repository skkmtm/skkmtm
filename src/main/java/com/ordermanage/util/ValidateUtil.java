package com.ordermanage.util;

import org.apache.log4j.Logger;

import java.math.BigDecimal;
import java.util.regex.Pattern;

/**
 * 数据校验工具类
 * 功能：
 * 1. 非空校验
 * 2. 手机号校验
 * 3. 金额校验（正数、非负）
 * 4. 日期格式校验
 */
public class ValidateUtil {
    private static final Logger logger = Logger.getLogger(ValidateUtil.class);
    // 手机号正则（简单版，支持11位，开头13/14/15/16/17/18/19）
    private static final Pattern PHONE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");
    // 日期格式正则（yyyy-MM-dd）
    private static final Pattern DATE_PATTERN = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");

    /**
     * 非空校验（字符串）
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * 非空校验（对象）
     */
    public static boolean isNull(Object obj) {
        return obj == null;
    }

    /**
     * 手机号格式校验
     */
    public static boolean isPhoneValid(String phone) {
        if (isEmpty(phone)) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * 金额校验（非负数）
     */
    public static boolean isAmountNonNegative(BigDecimal amount) {
        if (isNull(amount)) {
            return false;
        }
        return amount.compareTo(BigDecimal.ZERO) >= 0;
    }

    /**
     * 金额校验（正数）
     */
    public static boolean isAmountPositive(BigDecimal amount) {
        if (isNull(amount)) {
            return false;
        }
        return amount.compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * 日期格式校验（yyyy-MM-dd）
     */
    public static boolean isDateValid(String dateStr) {
        if (isEmpty(dateStr)) {
            return false;
        }
        return DATE_PATTERN.matcher(dateStr).matches();
    }

    /**
     * 合同金额校验（开票金额 ≤ 剩余可开票金额）
     * @param invoiceAmount 本次开票金额
     * @param remainAmount 剩余可开票金额（合同总金额-累计已开票金额）
     */
    public static boolean isInvoiceAmountValid(BigDecimal invoiceAmount, BigDecimal remainAmount) {
        if (!isAmountPositive(invoiceAmount) || !isAmountNonNegative(remainAmount)) {
            return false;
        }
        return invoiceAmount.compareTo(remainAmount) <= 0;
    }

    /**
     * 字符串长度校验
     */
    public static boolean isLengthBetween(String str, int min, int max) {
        if (isEmpty(str)) {
            return min <= 0;
        }
        int length = str.trim().length();
        return length >= min && length <= max;
    }
}