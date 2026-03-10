package com.rxzh.data.manage.exception.vivo;

import com.rxzh.data.dto.vivo.v2.VivoApiResponse;
import lombok.Getter;

// 优化后的异常类
@Getter
public class VivoApiException extends RuntimeException {

    private final int code;
    private final String msg;
    private final Object responseBody; // 保存完整的响应体


    // 构造函数1：基础构造
    public VivoApiException(int code, String msg) {
        super("vivo api 返回错误 code:" + code + ",msg:" + msg);
        this.code = code;
        this.msg = msg;
        this.responseBody = null;
    }

    // 构造函数2：包含响应体的构造
    public VivoApiException(int code, String msg, Object responseBody) {
        super("vivo api 返回错误 code:" + code + ",msg:" + msg);
        this.code = code;
        this.msg = msg;
        this.responseBody = responseBody;
    }

    // 构造函数3：从VivoApiResponse构造（推荐）
    public VivoApiException(VivoApiResponse<?> response) {
        super("vivo api 返回错误 code:" + response.getCode() + ",msg:" + response.getMessage());
        this.code = response.getCode();
        this.msg = response.getMessage();
        this.responseBody = response; // 保存完整的响应对象
    }

}
