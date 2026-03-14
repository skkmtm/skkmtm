package com.ordermanage.util;

import org.apache.log4j.Logger;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;

/**
 * Web工具类
 * 功能：
 * 1. 获取请求参数（处理空值）
 * 2. 发送JSON响应
 * 3. 重定向/转发
 * 4. 提示框跳转
 */
public class WebUtil {
    private static final Logger logger = Logger.getLogger(WebUtil.class);

    /**
     * 获取请求参数（空值返回""）
     */
    public static String getParameter(HttpServletRequest req, String paramName) {
        String value = req.getParameter(paramName);
        return value == null ? "" : value.trim();
    }

    /**
     * 获取Integer类型参数（空值返回0）
     */
    public static Integer getIntParameter(HttpServletRequest req, String paramName) {
        String value = getParameter(req, paramName);
        if (value.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            logger.error("参数转换Integer失败：paramName=" + paramName + "，value=" + value, e);
            return 0;
        }
    }

    /**
     * 获取Long类型参数（空值返回0L）
     */
    public static Long getLongParameter(HttpServletRequest req, String paramName) {
        String value = getParameter(req, paramName);
        if (value.isEmpty()) {
            return 0L;
        }
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            logger.error("参数转换Long失败：paramName=" + paramName + "，value=" + value, e);
            return 0L;
        }
    }

    /**
     * 获取BigDecimal类型参数（空值返回0.00）
     */
    public static BigDecimal getBigDecimalParameter(HttpServletRequest req, String paramName) {
        String value = getParameter(req, paramName);
        if (value.isEmpty()) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(value);
        } catch (NumberFormatException e) {
            logger.error("参数转换BigDecimal失败：paramName=" + paramName + "，value=" + value, e);
            return BigDecimal.ZERO;
        }
    }

    /**
     * 发送JSON响应
     */
    public static void sendJsonResponse(HttpServletResponse resp, Object data) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter writer = resp.getWriter();
        writer.write(JacksonUtil.objectToJson(data));
        writer.flush();
        writer.close();
    }

    /**
     * 提示框+跳转
     */
    public static void alertAndRedirect(HttpServletResponse resp, String msg, String url) throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter writer = resp.getWriter();
        writer.write("<script>alert('" + msg + "');window.location.href='" + url + "';</script>");
        writer.flush();
        writer.close();
    }

    /**
     * 提示框+返回上一页
     */
    public static void alertAndBack(HttpServletResponse resp, String msg) throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter writer = resp.getWriter();
        writer.write("<script>alert('" + msg + "');history.back();</script>");
        writer.flush();
        writer.close();
    }
}