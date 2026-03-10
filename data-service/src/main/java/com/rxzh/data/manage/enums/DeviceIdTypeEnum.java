package com.rxzh.data.manage.enums;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/1/24 13:51
 */
public enum DeviceIdTypeEnum {

    DEVID_UNKNOWN(0),
    IMEI(1),
    IDFA(2),
    ANDROIDID(3),
    MEID(4),
    OAID(5),
    TUID(6),
    CAID(7);

    private final int value;

    // 构造函数，用于初始化枚举常量的值
    DeviceIdTypeEnum(int value) {
        this.value = value;
    }

    // 获取枚举常量对应的值
    public int getValue() {
        return value;
    }

    // 根据值查找对应的枚举常量
    public static DeviceIdTypeEnum fromValue(int value) {
        for (DeviceIdTypeEnum type : values()) {
            if (type.getValue() == value) {
                return type;
            }
        }
        throw new IllegalArgumentException("No matching DeviceIdType for value: " + value);
    }
}
