package com.ghost.yu.ddmusic.server.common.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 线上状态：0-离线；1-在线
 * @author wuchen
 * @date 2025/7/9
 */
@AllArgsConstructor
@Getter
public enum UserLineStatusEnum {

    ON_LINE(1, "在线"),
    OFF_LINE(0, "离线");

    private final Integer code;
    private final String message;

    public static String getMessageByCode(Integer code) {
        for (UserLineStatusEnum value : UserLineStatusEnum.values()) {
            if (value.code.equals(code)) {
                return value.message;
            }
        }
        return null;
    }

}
