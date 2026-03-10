package com.rxzh.data.dto.vivo.v2;

import lombok.Data;

import java.util.Objects;

@Data
public class VivoApiResponse<T> {

    private int code;
    private String message;
    private T data;

    public boolean isSuccess() {
        return Objects.equals(code, 0);
    }
}
