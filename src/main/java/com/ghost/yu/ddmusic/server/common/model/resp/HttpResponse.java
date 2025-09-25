package com.ghost.yu.ddmusic.server.common.model.resp;

import com.ghost.yu.ddmusic.server.common.model.enums.RespEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author wuchen
 * @date 2025/7/9
 */
@Data
@AllArgsConstructor
@NoArgsConstructor

public class HttpResponse<T> implements Serializable {

    private Object code;

    private String msg;

    private T data;

    @Serial
    private static final long serialVersionUID = 498034109295390675L;

    public static <T> HttpResponse<T> data(T data) {
        HttpResponse<T> httpResponse = new HttpResponse<>();
        httpResponse.setMsg(RespEnum.SUCCESS.getMessage());
        httpResponse.setCode(RespEnum.SUCCESS.getCode());
        httpResponse.setData(data);
        return httpResponse;
    }

    public static <T> HttpResponse<T> error(Integer errorCode, String msg) {
        HttpResponse<T> httpResponse = new HttpResponse<>();
        httpResponse.setCode(errorCode);
        httpResponse.setMsg(msg);
        httpResponse.setData(null);
        return httpResponse;
    }

    public static <T> HttpResponse<T> error(String errorCode, String msg) {
        HttpResponse<T> httpResponse = new HttpResponse<>();
        httpResponse.setCode(errorCode);
        httpResponse.setMsg(msg);
        httpResponse.setData(null);
        return httpResponse;
    }

    public static <T> HttpResponse<T> error(String msg) {
        HttpResponse<T> httpResponse = new HttpResponse<>();
        httpResponse.setCode(RespEnum.INTERNAL_SERVER_ERROR.getCode());
        httpResponse.setMsg(msg);
        httpResponse.setData(null);
        return httpResponse;
    }

    public static <T> HttpResponse<T> error(RespEnum errorCode) {
        HttpResponse<T> httpResponse = new HttpResponse<>();
        httpResponse.setCode(errorCode.getCode());
        httpResponse.setMsg(errorCode.getMessage());
        httpResponse.setData(null);
        return httpResponse;
    }



}
