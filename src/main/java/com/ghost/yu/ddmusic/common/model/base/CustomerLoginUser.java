package com.ghost.yu.ddmusic.common.model.base;

import com.ghost.yu.ddmusic.common.model.enums.OllServerUserTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author wuchen
 * @date 2025/6/30
 */
@Data
@SuppressWarnings("unused")
@AllArgsConstructor
@NoArgsConstructor
public class CustomerLoginUser implements User {

    private Long userId;

    private String userName;

    private String defaultUserName;

    private String nickname;

    private Integer status;

    private String token;

    /**
     * @return 用户ID
     */
    @Override
    public Long getId() {
        return getUserId();
    }

    /**
     * 获取当前用户类型
     * 1:普通用户
     * 2:管理员
     * 3:超级管理员
     * 4:测试环境用户
     * 5：傀儡用户
     *
     * @return 用户类型
     */
    @Override
    public Integer getOllServerUserType() {
        return OllServerUserTypeEnum.USER.getCode();
    }
}
