package com.rxzh.data.utils;

import java.lang.reflect.Field;
import java.util.*;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/10 16:26
 */
public class ObjectValidator {

    /**
     * 通过反射校验类下属性是否为空
     * @param obj
     * @return
     */
    public static boolean allFieldsNotNull(Object obj) {
        if (obj == null) {
            return false;
        }

        Class<?> clazz = obj.getClass();
        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            field.setAccessible(true); // 允许访问私有字段

            try {
                Object value = field.get(obj);
                if (value == null) {
                    return false; // 发现 null 值，直接返回
                }

                // 额外校验：空字符串、空集合、空数组等
                if (value instanceof String && ((String) value).trim().isEmpty()) {
                    return false;
                }

                if (value instanceof Collection && ((Collection<?>) value).isEmpty()) {
                    return false;
                }

                if (value instanceof Map && ((Map<?, ?>) value).isEmpty()) {
                    return false;
                }

                if (value instanceof Object[] && ((Object[]) value).length == 0) {
                    return false;
                }

            } catch (IllegalAccessException e) {
                // 记录异常但继续校验其他字段
                System.err.println("无法访问字段 " + field.getName() + ": " + e.getMessage());
            }
        }

        return true; // 所有字段都非空
    }
}
