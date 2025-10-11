package com.ghost.yu.ddmusic.common.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 音乐平台枚举
 * @author fntp
 * @date 2025/10/11
 */
@AllArgsConstructor
@Getter
public enum MusicPlatformEnum {
    NETEASE(1, "netease", "网易云"),
    TENCENT(2, "tencent", "腾讯"),
    KUGOU(3, "kugou", "酷狗"),
    MI_GU(4, "migu", "咪咕"),;

    private final Integer id;

    private final String code;

    private final String name;

    public static MusicPlatformEnum getById(Integer id) {
        for (MusicPlatformEnum value : values()) {
            if (value.getId().equals(id)) {
                return value;
            }
        }
        return null;
    }

    public static MusicPlatformEnum getByCode(String code) {
        for (MusicPlatformEnum value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }

}
