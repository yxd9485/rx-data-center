package com.rxzh.data.manage.exception.oppo;

import com.rxzh.data.dto.oppo.resp.OppoApiResponse;
import lombok.Getter;

// 优化后的异常类
@Getter
public class OppoApiException extends RuntimeException {

    private final int code;
    private final String msg;
    private final Object responseBody; // 保存完整的响应体


    // 构造函数1：基础构造
    public OppoApiException(int code, String msg) {
        super("oppo api 返回错误 code:" + code + ",msg:" + msg);
        this.code = code;
        this.msg = msg;
        this.responseBody = null;
    }

    // 构造函数2：包含响应体的构造
    public OppoApiException(int code, String msg, Object responseBody) {
        super("oppo api 返回错误 code:" + code + ",msg:" + msg);
        this.code = code;
        this.msg = msg;
        this.responseBody = responseBody;
    }

    // 构造函数3：从OppoApiResponse构造（推荐）
    public OppoApiException(OppoApiResponse<?> response) {
        super("oppo api 返回错误 code:" + response.getCode() + ",msg:" + response.getMsg());
        this.code = response.getCode();
        this.msg = response.getMsg();
        this.responseBody = response; // 保存完整的响应对象
    }

}
