package com.ghost.yu.ddmusic.server.common.component.listener;

import com.ghost.yu.ddmusic.server.common.model.constant.CommonConstant;
import com.ghost.yu.ddmusic.server.common.model.event.admin.UserLineEvent;
import com.ghost.yu.ddmusic.server.common.utils.RedisUtils;
import lombok.extern.slf4j.Slf4j;
import org.noear.redisx.RedisClient;
import org.noear.solon.annotation.Component;
import org.noear.solon.annotation.Init;
import org.noear.solon.core.event.EventBus;

import java.util.concurrent.CompletableFuture;

/**
 * @author fntp
 * @date 2025/8/17
 */
@Slf4j
@Component
public class RedisKeyExpiredListener {

    /**
     * 初始化redisKey过期监听事件
     */
    @Init
    public void init() {
        // 单独开一个线程去处理 使用线程池
        CompletableFuture.runAsync(() -> {
            RedisClient client = RedisUtils.getClient();
            String targetTopic = "__keyevent@1__:expired";
            client.getBus().psubscribe((topic, message) -> {
                log.info("Topic {} Redis key expired event: {}", topic, message);
                onEvent(message);
            },  targetTopic);
        });
    }

    /**
     * 监听事件处理
     * @param message 消息
     */
    public void onEvent(String message) {
        log.info("Redis key expired event: {}", message);
        if (message.contains(CommonConstant.REDIS_USER_ONLINE_PREFIX)) {
            EventBus.publishAsync(new UserLineEvent(message));
        }
    }

}
