package com.ghost.yu.ddmusic.common.exception;

import com.ghost.yu.ddmusic.common.model.enums.RespEnum;

import java.io.Serial;

/**
 * @author wuchen
 */
public class ServerException extends RuntimeException implements ExceptionCode{

    @Serial
    private static final long serialVersionUID = -4754814336203583397L;

    public Object errorCode;

    public ServerException(Object errorCode) {
        this.errorCode = errorCode;
    }

    @Override
    public String getExceptionMessage() {
        if (this.errorCode instanceof RespEnum respEnum) {
            return respEnum.getMessage();
        }
        if (this.errorCode instanceof RespEnum.UserRespEnum userRespEnum) {
            return userRespEnum.getMessage();
        }
        return RespEnum.UNKNOWN_ERROR.getMessage();
    }

    /**
     * @return
     */
    @Override
    public Integer getExceptionCode() {
        if (this.errorCode instanceof RespEnum respEnum) {
            return respEnum.getCode();
        }
        if (this.errorCode instanceof RespEnum.UserRespEnum userRespEnum) {
            return userRespEnum.getCode();
        }
        return RespEnum.UNKNOWN_ERROR.getCode();
    }
}
