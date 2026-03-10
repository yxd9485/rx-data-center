package com.rxzh.data.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/10/10 13:51
 */
public class NumberUtils {

    /**
     * 根据字符串生成唯一数字
     * @param str
     * @return
     */
    public static long generateUniqueNumber(String str) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(str.getBytes());
            long hashValue = 0;
            for (byte b : hashBytes) {
                hashValue = (hashValue << 8) | (b & 0xff);
            }
            return Math.abs(hashValue);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return -1;
        }
    }
}
