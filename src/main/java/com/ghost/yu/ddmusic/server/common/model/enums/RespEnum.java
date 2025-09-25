package com.ghost.yu.ddmusic.server.common.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author wuchen
 * @date 2025/7/10
 */
@AllArgsConstructor
@Getter
public enum RespEnum {

    SUCCESS(200, "成功"),
    FAIL(500, "失败"),
    NOT_FOUND(404, "未找到"),
    UNAUTHORIZED(401, "未授权"),
    FORBIDDEN(403, "禁止访问"),
    INVALID_PARAM(400, "参数错误"),
    INTERNAL_SERVER_ERROR(500, "服务器错误"),
    NOT_IMPLEMENTED(501, "功能未实现"),
    SERVICE_UNAVAILABLE(503, "服务不可用"),
    GATEWAY_TIMEOUT(504, "网关超时"),
    REQUEST_TIMEOUT(408, "请求超时"),
    TOO_MANY_REQUESTS(429, "请求过多"),
    REQUEST_ENTITY_TOO_LARGE(413, "请求实体过大"),
    REQUEST_URI_TOO_LONG(414, "请求URI过长"),
    UNSUPPORTED_MEDIA_TYPE(415, "不支持的媒体类型"),
    REQUESTED_RANGE_NOT_SATISFIABLE(416, "请求范围不满足"),
    METHOD_NOT_ALLOWED(405, "方法不允许"),
    NOT_ACCEPTABLE(406, "不可接受"),
    CONFLICT(409, "冲突"),
    PRECONDITION_FAILED(412, "前置条件失败"),
    UNPROCESSABLE_ENTITY(422, "无法处理的实体"),
    LOCKED(423, "锁定"),
    FAILED_DEPENDENCY(424, "依赖失败"),
    TOO_EARLY(425, "请求太早"),
    UPGRADE_REQUIRED(426, "需要升级"),
    PRECONDITION_REQUIRED(428, "前置条件需要"),
    UNAVAILABLE_FOR_LEGAL_REASONS(451, "不可用于法律原因"),
    REQUEST_HEADER_FIELDS_TOO_LARGE(431, "请求头字段过大"),
    UNSUPPORTED_OPERATION(501, "不支持的操作"),
    UNKNOWN_ERROR(999, "未知错误"),;

    private final int code;
    private final String message;

    public static RespEnum getByCode(int code) {
        for (RespEnum value : values()) {
            if (value.code == code) {
                return value;
            }
        }
        return UNKNOWN_ERROR;
    }

    @AllArgsConstructor
    @Getter
    public enum UserRespEnum {
        USER_NOT_EXIST(1001, "用户不存在"),
        USER_EXIST(1002, "用户已存在"),
        USER_PASSWORD_ERROR(1003, "用户密码错误"),
        USER_NOT_LOGIN(1004, "用户未登录"),
        USER_NOT_ADMIN(1005, "用户不是管理员"),
        USER_NOT_ACTIVE(1006, "用户未激活"),
        USER_NOT_VERIFY(1007, "用户未验证"),
        USER_NOT_PERMISSION(1008, "用户无权限"),;
        private final int code;
        private final String message;
        public static UserRespEnum getByCode(int code) {
            for (UserRespEnum value : values()) {
                if (value.code == code) {
                    return value;
                }
            }
            return null;
        }
    }
}
