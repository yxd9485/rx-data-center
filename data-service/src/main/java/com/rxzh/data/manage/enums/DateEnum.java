package com.rxzh.data.manage.enums;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/19 13:53
 */
public enum DateEnum {

    NOW_DAY("当天"),

    Y_DAY("昨天");

    private final String value;


    DateEnum(String value) {
        this.value = value;
    }
    public String getValue() {
        return value;
    }
}
