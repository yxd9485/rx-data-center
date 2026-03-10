package com.rxzh.data.dto.oppo.resp;

import lombok.Data;

import java.util.Objects;

@Data
public class OppoApiResponse<T> {

    private int code;
    private String msg;
    private T data;

    public boolean isSuccess() {
        return Objects.equals(code, 0);
    }
}
