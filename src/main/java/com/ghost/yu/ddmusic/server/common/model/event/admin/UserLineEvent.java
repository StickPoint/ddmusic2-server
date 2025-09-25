package com.ghost.yu.ddmusic.server.common.model.event.admin;

import com.ghost.yu.ddmusic.server.common.model.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 用户在线状态事件
 * @author fntp
 * @date 2025/8/17
 */
@Data
@AllArgsConstructor
public class UserLineEvent implements BaseEvent {

    /**
     * 双写的时候存储的redisKey
     */
    private String redisBackupKey;


}
