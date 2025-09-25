package com.ghost.yu.ddmusic.server.common.config;

import org.noear.redisx.RedisClient;
import org.noear.solon.annotation.Bean;
import org.noear.solon.annotation.Configuration;
import org.noear.solon.annotation.Inject;

/**
 * RedisClient 配置
 * @author wuchen
 * @date 2025/7/18
 */
@Configuration
public class RedisConfig {

    /**
     * RedisClient Bean
     * @param client RedisClient
     * @return RedisClient
     */
    @Bean
    public RedisClient redisClient(@Inject("${redis.server}") RedisClient client) {
        return client;
    }

}
