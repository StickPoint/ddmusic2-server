package com.ghost.yu.ddmusic.server.common.model.base;

/**
 * 登录用户信息
 * @author wuchen
 */
public interface User {

    /**
     * @return 用户ID
     */
    Long getId();

    /**
     * 创建账户的时候默认生成的用户名
     * @return 用户+时间戳
     */
    //default String getDefaultSerialName() {
    //    return CommonConstant.USER_DEFAULT_NAME_VALUE_PREFIX + System.currentTimeMillis();
    //}

    /**
     * 获取当前用户类型
     * 1:普通用户
     * 2:管理员
     * 3:超级管理员
     * 4:测试环境用户
     * 5：傀儡用户
     * @return 用户类型
     */
    Integer getOllServerUserType();
}
