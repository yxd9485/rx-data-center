package com.rxzh.data.dto.base;


import java.io.Serializable;


/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/9/30 13:49
 */
public class BaseResponse<T> implements Serializable {

    private Integer code;

    private String message;

    private T data;

    private String trace_id;

    private String request_id;

    public BaseResponse() {
        this(0, "success", null);
    }

    public BaseResponse(Integer code, String message) {
        this(code, message, null);
    }

    public BaseResponse(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getTrace_id() {
        return trace_id;
    }

    public void setTrace_id(String trace_id) {
        this.trace_id = trace_id;
    }

    public String getRequest_id() {
        return request_id;
    }

    public void setRequest_id(String request_id) {
        this.request_id = request_id;
    }
}
