package com.ghost.yu.ddmusic.server.common.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author wuchen
 * @date 2025/7/9
 */
@AllArgsConstructor
@Getter
public enum UserStatusEnum {

    NORMAL(0, "正常"),
    DISABLED(1, "禁用"),
    DELETED(-1, "删除");

    private final Integer code;
    private final String message;

    public static String getMessageByCode(Integer code) {
        for (UserStatusEnum value : UserStatusEnum.values()) {
            if (value.code.equals(code)) {
                return value.message;
            }
        }
        return null;
    }

}
