package com.rxzh.data.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/11/5 16:30
 */
public class MD5Util {

    public static String toMD5(String originalString) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(originalString.getBytes());
            byte[] digest = md.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 文件MD5值
     * @param file
     * @return
     */
    public static String calculateMD5(File file) {
        try (FileInputStream fis = new FileInputStream(file);
             DigestInputStream dis = new DigestInputStream(fis, MessageDigest.getInstance("MD5"))) {

            // 读取文件并更新摘要
            byte[] buffer = new byte[8192];
            while (dis.read(buffer) != -1) {
                // 不需要额外处理，DigestInputStream 会自动更新摘要
            }

            // 获取最终的 MD5 摘要
            MessageDigest digest = dis.getMessageDigest();
            byte[] md5Bytes = digest.digest();

            // 转换为十六进制字符串
            StringBuilder sb = new StringBuilder();
            for (byte b : md5Bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException | IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
        System.out.println(toMD5("dsdss"));
        System.out.println(toMD5("dsdss"));

    }
}
