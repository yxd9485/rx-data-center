package com.rxzh.data.manage.enums.media;

import lombok.Getter;

import java.util.Map;
import java.util.HashMap;

/**
 * 百度api返回code
 */
@Getter
public enum BaiduRespCodeEnum {
    SUCCESS(0, "请求成功"),
    ;

    private final Integer code;
    private final String message;
    private static final Map<Integer, BaiduRespCodeEnum> CODE_MAP = new HashMap<>();

    static {
        for (BaiduRespCodeEnum value : values()) {
            CODE_MAP.put(value.getCode(), value);
        }
    }

    BaiduRespCodeEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public static BaiduRespCodeEnum getByCode(Integer code) {
        return code == null ? null : CODE_MAP.get(code);
    }
}
