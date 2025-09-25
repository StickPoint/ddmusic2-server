package com.ghost.yu.ddmusic.server.common.model.constant;

/**
 * @author wuchen
 * @date 2025/6/30
 */
public interface CommonConstant {
    /**
     * 用户id-字符串
     */
    String USER_ID_STR = "userId";
    /**
     * 用户名-字符串
     */
    String USER_NAME_STR = "username";
    /**
     * 用户昵称-字符串
     */
    String USER_NICK_NAME_STR = "nickname";
    /**
     * 用户状态-字符串
     */
    String USER_STATUS_STR = "status";
    /**
     * 用户token-header-key
     */
    String USER_TOKEN_HEADER_KEY = "Authorization";
    /**
     * 用户token-字符串
     */
    String USER_TOKEN_STR = "token";
    /**
     * 默认用户名前缀
     */
    String USER_DEFAULT_NAME_VALUE_PREFIX = "User";
    /**
     * jwt-用户信息-key
     */
    String JWT_USER_INFO_KEY = "userInfo";
    /**
     * JWT-密钥
     */
    String JWT_SECRET = "oll-server:user:jwt:secret:half";
    /**
     * 默认token过期时间
     */
    Long TOKEN_EXPIRED_SECONDS = 60 * 60 * 24 * 7L;
    /**
     * token过期时间增加天数
     */
    Integer TOKEN_PLUS_DEFAULT_DAYS = 7;

    Integer DELETED_YES = 1;

    Integer DELETED_NO = 0;

    /**
     * 左括号
     */
    String LEFT_BRACKET = "(";
    /**
     * 冒号
     */
    String COLON = ":";
    /**
     * 右括号
     */
    String RIGHT_BRACKET = ")";
    /**
     * 用户登录token-redis-key
     */
    String REDIS_USER_LOGIN_PREFIX = "user:token:";
    /**
     * 用户在线状态-redis-key
     */
    String REDIS_USER_ONLINE_PREFIX = "user:online:";
    /**
     * 备份redis前缀
     */
    String REDIS_BACKUP_PREFIX = "backup";
}
