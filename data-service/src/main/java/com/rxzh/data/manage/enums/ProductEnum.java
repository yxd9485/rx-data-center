package com.rxzh.data.manage.enums;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/5/28 11:22
 */
public enum ProductEnum {
    JD(12,"京东联盟");

    private final Integer value;

    private final String message;

    ProductEnum(Integer value,String message) {
        this.value = value;
        this.message = message;
    }

    public Integer getValue() {
        return value;
    }

    public String getMessage() {
        return message;
    }
}
