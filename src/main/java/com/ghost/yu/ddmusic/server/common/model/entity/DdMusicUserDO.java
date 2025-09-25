package com.ghost.yu.ddmusic.server.common.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


/**
 * 表名：ool_server_sys_user
 * 备注：系统用户表
 * 数据库持久层对象
 * @author wuchen
 */
@TableName(value = "oll_server_sys_user")
@Data

@AllArgsConstructor
@NoArgsConstructor
//@AutoMappers({
//    @AutoMapper(target = AdminUserVO.class),
//    @AutoMapper(target = AdminLoginUser.class)
//})
public class DdMusicUserDO {
    /**
     * id
     */
    @TableId(type = IdType.AUTO)
    //@AutoMappings({
    //        @AutoMapping(targetClass = AdminUserVO.class, target = "userId"),
    //        @AutoMapping(targetClass = AdminLoginUser.class, target = "userId")
    //})
    private Long id;

    /**
     * 用户名
     */
    private String userName;
    /**
     * 默认系统用户名
     */
    private String defaultUserName;

    /**
     * 昵称
     */
    private String nickName;

    /**
     * 密码
     */
    private String password;
    /**
     * 手机号区域：中国就是 86
     */
    private String phoneRegion;

    /**
     * 手机
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 性别,0-女,1-男,2-未知
     */
    private Integer gender;

    /**
     * 状态，0：启用，1：禁用，-1：删除
     */
    private Integer status;

    /**
     * 线上状态：0-离线；1-在线
     */
    private Integer lineStatus;

    /**
     * 注册类型
     */
    private String registerType;

    /**
     * 备注
     */
    private String remark;

    /**
     * 是否删除：0-未删除；1-删除
     */
	@TableLogic
    private Integer deleted;

    /**
     * 添加时间
     */
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 创建人id
     */
    private Long createBy;

    /**
     * 修改人id
     */
    private Long updateBy;


}