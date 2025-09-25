package com.ghost.yu.ddmusic.server.common.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 登录用户类型枚举
 * 1:普通用户
 * 2:管理员
 * 3:超级管理员
 * 4:测试环境用户
 * 5：傀儡用户
 * @author wuchen
 * @date 2025/7/12
 */
@AllArgsConstructor
@Getter
@SuppressWarnings("unused")
public enum OllServerUserTypeEnum {

    USER(1, "普通用户"),
    ADMIN(2, "管理员"),
    SUPER_ADMIN(3, "超级管理员"),
    TEST(4, "测试环境用户"),
    PUPPET(5, "傀儡用户");

    /**
     * 登录用户类型枚举
     */
    private final Integer code;
    /**
     * 登录用户类型枚举描述
     */
    private final String desc;

    /**
     * 根据code获取描述
     * @param code  code
     * @return 描述
     */
    public static String getDesc(Integer code) {
        for (OllServerUserTypeEnum value : OllServerUserTypeEnum.values()) {
            if (value.getCode().equals(code)) {
                return value.getDesc();
            }
        }
        return null;
    }

    /**
     * 根据code获取枚举
     * @param code  code
     * @return 枚举
     */
    public static OllServerUserTypeEnum getByCode(Integer code) {
        for (OllServerUserTypeEnum value : OllServerUserTypeEnum.values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }

}
