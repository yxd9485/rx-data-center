package com.rxzh.data.manage.exception;

/**
 * description: 支付统一异常<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/10/1 17:11
 */
public class RxDataException extends RuntimeException {

    private int code;

    private String message;

    private Throwable throwable;

    public RxDataException() {
        super();
    }

    public RxDataException(int code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    public RxDataException(int code, String message, Throwable throwable) {
        super(message);
        this.code = code;
        this.message = message;
        this.throwable = throwable;
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.message;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }
}
