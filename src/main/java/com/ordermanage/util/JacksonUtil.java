package com.ordermanage.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.apache.log4j.Logger;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

/**
 * JSON工具类（基于Jackson）
 * 功能：
 * 1. 对象转JSON字符串
 * 2. JSON字符串转对象/List/Map
 * 3. 解决Date/LocalDateTime序列化格式问题
 */
public class JacksonUtil {
    private static final Logger logger = Logger.getLogger(JacksonUtil.class);
    // 全局ObjectMapper（单例）
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    // 静态代码块：配置序列化规则
    static {
        // 注册Java8时间模块（解决LocalDateTime序列化）
        OBJECT_MAPPER.registerModule(new JavaTimeModule());
        // 关闭日期转为时间戳，自定义日期格式
        OBJECT_MAPPER.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        OBJECT_MAPPER.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
        // 忽略空值字段
        OBJECT_MAPPER.setSerializationInclusion(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL);
    }

    /**
     * 对象转JSON字符串
     */
    public static String objectToJson(Object obj) {
        try {
            return OBJECT_MAPPER.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            logger.error("对象转JSON失败：", e);
            throw new RuntimeException("JSON序列化失败", e);
        }
    }

    /**
     * JSON字符串转单个对象
     */
    public static <T> T jsonToObject(String jsonStr, Class<T> clazz) {
        try {
            return OBJECT_MAPPER.readValue(jsonStr, clazz);
        } catch (JsonProcessingException e) {
            logger.error("JSON转对象失败：", e);
            throw new RuntimeException("JSON反序列化失败", e);
        }
    }

    /**
     * JSON字符串转List集合
     */
    public static <T> List<T> jsonToList(String jsonStr, Class<T> clazz) {
        try {
            return OBJECT_MAPPER.readValue(jsonStr,
                    OBJECT_MAPPER.getTypeFactory().constructCollectionType(List.class, clazz));
        } catch (JsonProcessingException e) {
            logger.error("JSON转List失败：", e);
            throw new RuntimeException("JSON反序列化失败", e);
        }
    }

    /**
     * JSON字符串转Map
     */
    public static Map<String, Object> jsonToMap(String jsonStr) {
        try {
            return OBJECT_MAPPER.readValue(jsonStr, Map.class);
        } catch (JsonProcessingException e) {
            logger.error("JSON转Map失败：", e);
            throw new RuntimeException("JSON反序列化失败", e);
        }
    }
}