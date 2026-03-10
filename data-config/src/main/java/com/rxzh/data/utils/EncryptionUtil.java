package com.rxzh.data.utils;

import java.security.MessageDigest;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/10/30 22:24
 */
public class EncryptionUtil {

    /**
     * sha256加密
     *
     * @param str
     *            指定字符串
     * @return 加密后的字符串
     */
    public static String sha256(String str) {
        try {
            str = (str == null ? "" : str);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes("UTF-8"));

            byte[] bytes = messageDigest.digest();
            StringBuilder builder = new StringBuilder();
            String temp;
            for (int i = 0; i < bytes.length; i++) {
                temp = Integer.toHexString(bytes[i] & 0xFF);
                if (temp.length() == 1) {
                    builder.append("0");
                }
                builder.append(temp);
            }

            return builder.toString();
        } catch (Exception e) {
            throw new RuntimeException("sha256加密失败",e);
        }
    }

    public static String encryptIDCard(String idCardNumber) {
        if (idCardNumber == null || idCardNumber.length() < 9) {
            throw new IllegalArgumentException("无效的身份证号");
        }

        // 提取前4位和后4位
        String frontFour = idCardNumber.substring(0, 4);
        String backFour = idCardNumber.substring(idCardNumber.length() - 4);

        // 生成中间部分的*号字符串
        int middleLength = idCardNumber.length() - 8;
        StringBuilder middlePart = new StringBuilder();
        for (int i = 0; i < middleLength; i++) {
            middlePart.append("*");
        }
        // 拼接加密后的身份证号
        return frontFour + middlePart.toString() + backFour;
    }

    public static String encryptName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("无效的姓名");
        }

        String[] nameParts = name.split("");
        StringBuilder encryptedName = new StringBuilder();

        for (int i = 0; i < nameParts.length - 1; i++) {
            encryptedName.append("*");
        }
        encryptedName.append(nameParts[nameParts.length - 1]);

        return encryptedName.toString();
    }
}
