package com.rxzh.data.manage.enums;

/**
 * description: 媒体<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/1/23 19:21
 */
public enum CanlPipEnum {
    JL(1,"巨量"),

    GDT(2,"广点通"),

    QTT(3,"趣头条"),

    VIVO(4,"vivo"),

    KS(5,"快手"),

    BD(6,"百度"),

    OPPO(7,"oppo"),

    XIAOMI(8,"小米"),

    HONOR(9,"荣耀");

    private final Integer key;


    private final String value;


    CanlPipEnum(Integer key,String value) {
        this.key = key;
        this.value = value;
    }
    public String getValue() {
        return value;
    }
    public Integer getKey() {
        return key;
    }
}
