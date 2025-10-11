package com.ghost.yu.ddmusic.common.utils;

import com.alibaba.fastjson2.JSON;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTCreator;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.ghost.yu.ddmusic.common.exception.ErrorCode;
import com.ghost.yu.ddmusic.common.exception.ServerException;
import com.ghost.yu.ddmusic.common.model.base.AdminLoginUser;
import com.ghost.yu.ddmusic.common.model.constant.CommonConstant;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Objects;

/**
 * @author tanghc
 */
@Slf4j
public class JwtUtils {

    public static String createAdminJwt(AdminLoginUser userInfo, int timeoutDays) {
        JWTCreator.Builder builder = JWT.create();
        builder.withClaim(CommonConstant.JWT_USER_INFO_KEY, JSON.toJSONString(userInfo));
        LocalDateTime expiredDay = LocalDateTime.now().plusDays(timeoutDays);
        Date expiredDate = Date.from(expiredDay.atZone(ZoneId.systemDefault()).toInstant());
        try {
            String token = builder
                    // 过期时间
                    .withExpiresAt(expiredDate)
                    // 创建时间
                    .withIssuedAt(new Date())
                    // 签名
                    .sign(Algorithm.HMAC256(CommonConstant.JWT_SECRET));
            log.info("生成jwt成功:{}", token);
            // 存在redis中
            RedisUtils.set(CommonConstant.REDIS_USER_LOGIN_PREFIX + userInfo.getUserId(),  token);
            return token;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServerException(ErrorCode.JWT_CREATE.getCode());
        }
    }

    public static AdminLoginUser verifyAdminJwt(String token) {
        JWTVerifier verifier;
        try {
            verifier = JWT.require(Algorithm.HMAC256(CommonConstant.JWT_SECRET)).build();
        } catch (Exception e) {
            log.error("验证jwt失败", e);
            throw new ServerException(ErrorCode.JWT_ERROR.getCode());
        }
        DecodedJWT jwt;
        try {
            jwt = verifier.verify(token);
        } catch (TokenExpiredException e) {
            throw new ServerException(ErrorCode.JWT_EXPIRED.getCode());
        } catch (Exception e) {
            log.error("验证jwt失败", e);
            throw new ServerException(ErrorCode.JWT_ERROR.getCode());
        }
        Claim userInfoClaim = jwt.getClaim(CommonConstant.JWT_USER_INFO_KEY);
        if (Objects.nonNull(userInfoClaim)) {
            String userInfoJsonStr = userInfoClaim.as(String.class);
            AdminLoginUser currentUser = JSON.parseObject(userInfoJsonStr, AdminLoginUser.class);
            log.info("验证jwt成功:{}", JSON.toJSONString(currentUser));
            // 校验Redis token
            String existUserToken = RedisUtils.get("user:token:" + currentUser.getUserId());
            if (StringUtils.isEmpty(existUserToken)) {
                log.error("用户token Redis验证失败:{}", "用户已退出登录");
                return null;
            }
            return currentUser;
        }
        log.error("验证jwt失败:{}", "用户不存在");
        return null;
    }

    /**
     * 将token删除，让token失效
     *
     * @param userId userId
     */
    public static void expiredToken(Long userId) {
        RedisUtils.remove("user:token:" + userId);
    }

}
