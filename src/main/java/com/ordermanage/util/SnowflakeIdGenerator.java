package com.ordermanage.util;

import org.apache.log4j.Logger;

/**
 * 雪花算法ID生成器
 * 生成64位Long型唯一ID：
 * 1位符号位 + 41位时间戳 + 10位机器码（5位机房+5位机器） + 12位序列号
 * 特点：全局唯一、趋势递增、高性能
 */
public class SnowflakeIdGenerator {
    private static final Logger logger = Logger.getLogger(SnowflakeIdGenerator.class);

    // 起始时间戳（2024-01-01 00:00:00）
    private static final long START_TIMESTAMP = 1704067200000L;

    // 各部分位数
    private static final long WORKER_ID_BITS = 5L; // 机房+机器：5+5=10位
    private static final long DATA_CENTER_ID_BITS = 5L;
    private static final long SEQUENCE_BITS = 12L;

    // 最大值
    private static final long MAX_WORKER_ID = ~(-1L << WORKER_ID_BITS); // 31
    private static final long MAX_DATA_CENTER_ID = ~(-1L << DATA_CENTER_ID_BITS); // 31
    private static final long MAX_SEQUENCE = ~(-1L << SEQUENCE_BITS); // 4095

    // 位移数
    private static final long WORKER_ID_SHIFT = SEQUENCE_BITS; // 12
    private static final long DATA_CENTER_ID_SHIFT = SEQUENCE_BITS + WORKER_ID_BITS; // 17
    private static final long TIMESTAMP_SHIFT = SEQUENCE_BITS + WORKER_ID_BITS + DATA_CENTER_ID_BITS; // 22

    // 机房ID（自定义，单机部署填0）
    private final long dataCenterId;
    // 机器ID（自定义，单机部署填0）
    private final long workerId;
    // 序列号（毫秒内自增）
    private long sequence = 0L;
    // 上一次生成ID的时间戳
    private long lastTimestamp = -1L;

    // 单例实例
    private static volatile SnowflakeIdGenerator INSTANCE;

    /**
     * 私有构造方法
     */
    private SnowflakeIdGenerator(long dataCenterId, long workerId) {
        if (dataCenterId > MAX_DATA_CENTER_ID || dataCenterId < 0) {
            throw new IllegalArgumentException("Data center ID can't be greater than " + MAX_DATA_CENTER_ID + " or less than 0");
        }
        if (workerId > MAX_WORKER_ID || workerId < 0) {
            throw new IllegalArgumentException("Worker ID can't be greater than " + MAX_WORKER_ID + " or less than 0");
        }
        this.dataCenterId = dataCenterId;
        this.workerId = workerId;
        logger.info("雪花算法ID生成器初始化成功：机房ID=" + dataCenterId + "，机器ID=" + workerId);
    }

    /**
     * 获取单例实例（默认机房ID=0，机器ID=0）
     */
    public static SnowflakeIdGenerator getInstance() {
        if (INSTANCE == null) {
            synchronized (SnowflakeIdGenerator.class) {
                if (INSTANCE == null) {
                    INSTANCE = new SnowflakeIdGenerator(0, 0);
                }
            }
        }
        return INSTANCE;
    }

    /**
     * 生成唯一ID
     */
    public synchronized long nextId() {
        long currentTimestamp = System.currentTimeMillis();

        // 时钟回拨检查
        if (currentTimestamp < lastTimestamp) {
            logger.error("时钟回拨！上一次时间：" + lastTimestamp + "，当前时间：" + currentTimestamp);
            throw new RuntimeException("Clock moved backwards. Refusing to generate id");
        }

        // 同一毫秒内，序列号自增
        if (currentTimestamp == lastTimestamp) {
            sequence = (sequence + 1) & MAX_SEQUENCE;
            // 序列号溢出（4095），等待下一毫秒
            if (sequence == 0) {
                currentTimestamp = waitNextMillis(lastTimestamp);
            }
        } else {
            // 不同毫秒，序列号重置为0
            sequence = 0L;
        }

        lastTimestamp = currentTimestamp;

        // 拼接ID：时间戳 + 机房ID + 机器ID + 序列号
        return ((currentTimestamp - START_TIMESTAMP) << TIMESTAMP_SHIFT)
                | (dataCenterId << DATA_CENTER_ID_SHIFT)
                | (workerId << WORKER_ID_SHIFT)
                | sequence;
    }

    /**
     * 等待下一毫秒
     */
    private long waitNextMillis(long lastTimestamp) {
        long timestamp = System.currentTimeMillis();
        while (timestamp <= lastTimestamp) {
            timestamp = System.currentTimeMillis();
        }
        return timestamp;
    }

    /**
     * 测试方法
     */
    public static void main(String[] args) {
        SnowflakeIdGenerator generator = SnowflakeIdGenerator.getInstance();
        for (int i = 0; i < 10; i++) {
            System.out.println(generator.nextId());
        }
    }
}