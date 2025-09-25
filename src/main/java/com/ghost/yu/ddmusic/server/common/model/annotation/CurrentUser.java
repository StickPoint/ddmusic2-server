package com.ghost.yu.ddmusic.server.common.model.annotation;

import java.lang.annotation.*;

/**
 * @author wuchen
 * @date 2025/7/12
 */
@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface CurrentUser {

    /**
     * 是否必填
     * @return true: 必填
     */
    boolean required() default true;

    /**
     * 需要的角色
     * @return 角色数组
     */
    int[] requiredRoles() default {};

    /**
     * 需要的权限
     * @return 权限数组
     */
    String[] requiredPermissions() default {};

}
