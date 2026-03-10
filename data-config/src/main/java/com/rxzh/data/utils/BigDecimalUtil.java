package com.rxzh.data.utils;

import java.math.BigDecimal;

/**
 * description: 精度计算工具类<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/10/16 11:33
 */
public class BigDecimalUtil {
    public static boolean isZero(BigDecimal number) {
        return number.compareTo(BigDecimal.ZERO) == 0;
    }

    // 加法
    public static BigDecimal add(BigDecimal amount1, BigDecimal amount2) {
        if (amount1 == null || amount2 == null) {
            return null;
        }
        return amount1.add(amount2);
    }

    // 减法
    public static BigDecimal subtract(BigDecimal amount1, BigDecimal amount2) {
        if (amount1 == null || amount2 == null) {
            return null;
        }
        return amount1.subtract(amount2).setScale(2,BigDecimal.ROUND_HALF_UP);
    }

    // 乘法
    public static BigDecimal multiply(BigDecimal amount, BigDecimal multiplier) {
        if (amount == null || multiplier == null) {
            return null;
        }
        return amount.multiply(multiplier).setScale(2,BigDecimal.ROUND_HALF_UP);
    }

    // 除法
    public static BigDecimal divide(BigDecimal dividend, BigDecimal divisor) {
        if (dividend == null || divisor == null || isZero(divisor)) {
            return null;
        }
        return dividend.divide(divisor, 2, BigDecimal.ROUND_HALF_UP);
    }

    public static boolean isInRange(String percentage, String min, String max) {
        try {
            double value = parsePercentage(percentage);
            double lower = parsePercentage(min);
            double upper = parsePercentage(max);

            return value >= lower && value < upper;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static double parsePercentage(String percentStr) {
        String numberStr = percentStr.replace("%", "").trim();
        return Double.parseDouble(numberStr) / 100.0;
    }

    public static void main(String[] args) {
        String a = "9.00%";
        String a1 = "0.00%";
        String a2 = "10%";
        System.out.println(isInRange(a,a1,a2));
        System.out.println(new BigDecimal("0.2"));


        BigDecimal amount1 = new BigDecimal(0);
        BigDecimal amount2 = new BigDecimal(0.95);

        BigDecimal sum = BigDecimalUtil.add(amount1, amount2);
        System.out.println("两数之和：" + sum.toString());
        System.out.println(0.0003+0.95);

        BigDecimal difference = BigDecimalUtil.subtract(amount1, amount2);
        System.out.println("两数之差：" + difference);

        BigDecimal product = BigDecimalUtil.multiply(amount1, amount2);
        System.out.println("两数之积：" + product);

        BigDecimal quotient = BigDecimalUtil.divide(amount1, amount2);
        System.out.println("两数之商：" + quotient);
    }
}
