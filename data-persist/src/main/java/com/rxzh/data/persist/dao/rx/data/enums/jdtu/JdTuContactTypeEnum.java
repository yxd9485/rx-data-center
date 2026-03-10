package com.rxzh.data.persist.dao.rx.data.enums.jdtu;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

/**
 * 京东外卖联系方式枚举
 */
@Getter
public enum JdTuContactTypeEnum {
    PHONE(0, "电话"),
    WECHAT(1, "微信");

    private static final Map<Integer, JdTuContactTypeEnum> lookup = new HashMap<>();
    static {
        for (JdTuContactTypeEnum type : JdTuContactTypeEnum.values()) {
            lookup.put(type.getCode(), type);
        }
    }

    private final int code;
    private final String description;

    JdTuContactTypeEnum(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public static JdTuContactTypeEnum fromValue(int value) {
        return lookup.getOrDefault(value, null);
    }
}