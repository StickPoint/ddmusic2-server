package com.ghost.yu.ddmusic.common.utils;

import com.alibaba.fastjson2.JSON;
import com.ghost.yu.ddmusic.common.context.SolonContext;
import com.ghost.yu.ddmusic.common.model.constant.CommonConstant;
import lombok.extern.slf4j.Slf4j;
import org.noear.redisx.RedisClient;
import org.noear.redisx.plus.RedisBus;

import java.util.Map;

/**
 * RedisX工具类
 * @author wuchen
 * @date 2025/7/27
 */
@Slf4j
@SuppressWarnings("all")
public class RedisUtils {

    public static final Integer DEFAULT_EXPIRED_TIME_30_DAYS_SECONDS = 2592000;
    public static final Integer DEFAULT_EXPIRED_TIME_15_DAYS_SECONDS = 1296000;
    public static final Integer DEFAULT_EXPIRED_TIME_7_DAYS_SECONDS = 604800;
    public static final Integer DEFAULT_EXPIRED_TIME_1_DAYS_SECONDS = 86400;
    public static final Integer DEFAULT_EXPIRED_TIME_1_HOURS_SECONDS = 3600;
    public static final Integer DEFAULT_EXPIRED_TIME_1_MINUTES_SECONDS = 60;

    /**
     * 设置缓存
     * @param key 缓存key
     * @param value 缓存Value
     */
    public static void set(String key, String value) {
        log.info("set redis key: {}, value: {}", key, value);
        SolonContext.getBean(RedisClient.class).open(session -> {
            session.key(key).expire(DEFAULT_EXPIRED_TIME_1_DAYS_SECONDS).set(value);
        });
    }

    public static RedisClient getClient() {
        return SolonContext.getBean(RedisClient.class);
    }

    /**
     * 获取缓存
     * @param key 缓存key
     * @return 缓存Value
     */
    public static String get(String key) {
        log.info("get redis key: {}", key);
        return SolonContext.getBean(RedisClient.class).openAndGet(session -> session.key(key).get());
    }

    /**
     * 删除缓存
     * @param key 缓存key
     * @return 删除结果
     */
    public static boolean remove(String key) {
        log.info("remove redis key: {}", key);
        SolonContext.getBean(RedisClient.class).open(session -> session.key(key).delete());
        return Boolean.TRUE;
    }

    /**
     * 设置缓存
     * @param key 缓存key
     * @param value 缓存Value
     * @param expiredSeconds 过期时间
     */
    public static void set(String key, String value, Integer expiredSeconds) {
        log.info("set redis key: {}, value: {}, expiredSeconds: {}", key, value, expiredSeconds);
        SolonContext.getBean(RedisClient.class).open(session -> {
            session.key(key).expire(expiredSeconds).set(value);
        });
    }

    /**
     * 过期回调数据双写缓存
     * @param prefix 前缀
     * @param key 缓存key
     * @param value 缓存Value
     * @param expiredSeconds 缓存过期时间
     */
    public static void setKeyWithBackup(String prefix, String key, String value, Integer expiredSeconds) {
        log.info("setKeyWithBackup redis key: {}, value: {}, expiredSeconds: {}", key, value, expiredSeconds);
        SolonContext.getBean(RedisClient.class).open(session -> {
            session.key(prefix + key).expire(expiredSeconds).set(value);
        });
        SolonContext.getBean(RedisClient.class).open(session -> {
            session.key(CommonConstant.REDIS_BACKUP_PREFIX + prefix + key).set(value);
        });
    }

    /**
     * 删除缓存
     * @param key 缓存key
     */
    public static void delete(String key) {
        log.info("delete redis key: {}", key);
        SolonContext.getBean(RedisClient.class).open(session -> {
            session.key(key).delete();
        });
    }

    /**
     * 批量设置缓存
     * @param key 缓存key
     * @param valueMap 缓存Value
     */
    public static void hSet(String key, Map<String, String> valueMap) {
        log.info("hSet redis key: {}, valueMap: {}", key, JSON.toJSONString(valueMap));
        SolonContext.getBean(RedisClient.class).open(session -> {
            valueMap.forEach((k, v) -> session.key(key).hashSet(k, v).expire(DEFAULT_EXPIRED_TIME_1_HOURS_SECONDS));
        });
    }

    /**
     * 批量设置缓存
     * @param key 缓存key
     * @param valueMap 缓存Value
     * @param expiredSeconds 缓存过期时间
     */
    public static void hSet(String key, Map<String, String> valueMap, Integer expiredSeconds) {
        log.info("hSet redis key: {}, valueMap: {}, expiredSeconds: {}", key, JSON.toJSONString(valueMap), expiredSeconds);
        SolonContext.getBean(RedisClient.class).open(session -> {
            valueMap.forEach((k, v) -> session.key(key).hashSet(k, v).expire(expiredSeconds));
        });
    }

    /**
     * 批量获取缓存
     * @param key 缓存key
     * @return 缓存Value
     */
    public static Map<String, String> hGet(String key) {
        log.info("hGet redis key: {}", key);
        return SolonContext.getBean(RedisClient.class).openAndGet(session -> session.key(key).hashGetAll());
    }

    /**
     * 获取RedisBus
     * @return RedisBus
     */
    public static RedisBus getRedisBus() {
        log.info("getRedisBus");
        return SolonContext.getBean(RedisClient.class).getBus();
    }


}
