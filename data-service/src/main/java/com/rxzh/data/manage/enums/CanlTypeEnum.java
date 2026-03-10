package com.rxzh.data.manage.enums;

/**
 * description: 客户<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/1/23 19:15
 */
public enum CanlTypeEnum {

    MT("美团"),

    KS("快手"),

    WPH("唯品会"),

    TB("淘宝"),
    ;

    private final String value;

    CanlTypeEnum(String value) {
        this.value = value;
    }
    public String getValue() {
        return value;
    }


}
