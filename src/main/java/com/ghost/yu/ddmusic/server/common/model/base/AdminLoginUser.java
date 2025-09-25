package com.ghost.yu.ddmusic.server.common.model.base;

import com.ghost.yu.ddmusic.server.common.model.enums.OllServerUserTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author wuchen
 * @date 2025/6/30
 */
@Data
@SuppressWarnings("unused")
@AllArgsConstructor
@NoArgsConstructor
//@AutoMappers( {
//        @AutoMapper(target = AdminUserVO.class),
//        @AutoMapper(target = OllServerSysUserDO.class)
//})
public class AdminLoginUser implements User, Serializable {

    @Serial
    private static final long serialVersionUID = 2522933156719584442L;
    /**
     * 用户ID
     */
    private Long userId;
    /**
     * 用户名
     */
    private String userName;
    /**
     * 默认用户名
     */
    private String defaultUserName;
    /**
     * 昵称
     */
    private String nickName;
    /**
     * 状态
     */
    private Integer status;
    /**
     * 在线状态
     */
    private Integer lineStatus;
    /**
     * 登录token
     */
    private String token;
    /**
     * 密码
     */
    private String password;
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
        return OllServerUserTypeEnum.ADMIN.getCode();
    }
}
