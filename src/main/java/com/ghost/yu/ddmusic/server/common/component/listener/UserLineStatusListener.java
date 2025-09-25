package com.ghost.yu.ddmusic.server.common.component.listener;

import com.alibaba.fastjson2.JSON;
import com.ghost.yu.common.context.SolonContext;
import com.ghost.yu.common.model.constant.CommonConstant;
import com.ghost.yu.common.model.enums.UserLineStatusEnum;
import com.ghost.yu.common.model.event.admin.UserLineEvent;
import com.ghost.yu.common.utils.RedisUtils;
import com.ghost.yu.service.admin.OllServerSysUserService;
import lombok.extern.slf4j.Slf4j;
import org.noear.solon.annotation.Component;
import org.noear.solon.core.event.EventListener;

/**
 * @author fntp
 * @date 2025/8/17
 */
@Component
@Slf4j
public class UserLineStatusListener implements EventListener<UserLineEvent> {

    /**
     * 监听用户上下线事件
     * @param userLineEvent 用户上下线事件
     */
    @Override
    public void onEvent(UserLineEvent userLineEvent) throws Throwable{
        log.info("current method named onEvent called with params :{}", JSON.toJSONString(userLineEvent));
        String redisBackupKey = userLineEvent.getRedisBackupKey();
        Long userId = Long.valueOf(RedisUtils.get(CommonConstant.REDIS_BACKUP_PREFIX + redisBackupKey));
        RedisUtils.delete(redisBackupKey);
        OllServerSysUserService userService = SolonContext.getBean(OllServerSysUserService.class);
        userService.updateLineStatus(userId, UserLineStatusEnum.OFF_LINE.getCode());
    }
}
