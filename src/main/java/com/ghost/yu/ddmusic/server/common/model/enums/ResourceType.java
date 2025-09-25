package com.ghost.yu.ddmusic.server.common.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/** 0:目录 1:菜单 2:按钮
 * @author fntp
 * @date 2025/8/20
 */
@AllArgsConstructor
@Getter
public enum ResourceType {

    DIR(0, "目录"),
    MENU(1, "菜单"),
    BUTTON(2, "按钮");

    private final Integer value;
    private final String desc;

    /**
     * 根据value获取枚举
     */
    public static ResourceType getByValue(Integer value) {
        for (ResourceType resourceType : ResourceType.values()) {
            if (resourceType.value.equals(value)) {
                return resourceType;
            }
        }
        return null;
    }

}
