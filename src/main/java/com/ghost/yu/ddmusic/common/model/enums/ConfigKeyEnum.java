package com.ghost.yu.ddmusic.common.model.enums;

import com.ghost.yu.ddmusic.common.config.SolonConfigs;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author wuchen
 */
@AllArgsConstructor
@Getter
public enum ConfigKeyEnum {
    JWT_TIMEOUT_DAYS("admin.jwt-timeout-days", "365"),
    JWT_SECRET("admin.jwt.secret", "");

    private final String key;

    private final String defaultValue;

    public String getValue() {
        return getValue(this.defaultValue);
    }

    public String getValue(String defaultValue) {
        return SolonConfigs.getValue(this, defaultValue);
    }

}
