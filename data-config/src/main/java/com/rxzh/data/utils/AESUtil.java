package com.rxzh.data.utils;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;

@Slf4j
public class AESUtil {
    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";
    private static final String KEY = "!@#_123_sda_12!_";
    private static final String IV = "ABCDEF1234567890";

    public static String encrypt(String data) {
        return encrypt(data, KEY, IV, ALGORITHM);
    }

    public static String encrypt(String data, String key) {
        return encrypt(data, key, ALGORITHM);
    }

    public static String encrypt(String data, String key, String algorithm) {
        return encrypt(data, key, null, algorithm);
    }

    public static String encrypt(String data, String key, String iv, String algorithm) {
        byte[] ib = null;
        if (iv != null) {
            ib = iv.getBytes(StandardCharsets.UTF_8);
        }
        return encrypt(data.getBytes(StandardCharsets.UTF_8), key.getBytes(StandardCharsets.UTF_8), ib, algorithm);
    }

    public static String encrypt(byte[] data, byte[] key, byte[] iv, String algorithm) {
        try {
            SecretKeySpec keySpec = new SecretKeySpec(key, "AES");
            Cipher cipher = Cipher.getInstance(algorithm);
            if (iv != null) {
                cipher.init(Cipher.ENCRYPT_MODE, keySpec, new IvParameterSpec(iv));
            } else {
                cipher.init(Cipher.ENCRYPT_MODE, keySpec);
            }
            return Base64Utils.safeUrlBase64Encode(cipher.doFinal(data));
        } catch (Exception e) {
            log.error("AES encrypt error", e);
        }
        return null;
    }

    public static String decrypt(String data) {
        return decrypt(data, KEY, IV, ALGORITHM);
    }

    public static String decrypt(String data, String key) {
        return decrypt(data, key, ALGORITHM);
    }

    public static String decrypt(String data, String key, String algorithm) {
        return decrypt(data, key, null, algorithm);
    }

    public static String decrypt(String data, byte[] key, String algorithm) {
        return new String(decrypt(Base64Utils.safeUrlBase64Decode(data), key, null, algorithm), StandardCharsets.UTF_8);
    }

    public static String decrypt(String data, String key, String iv, String algorithm) {
        byte[] ib = null;
        if (iv != null) {
            ib = iv.getBytes(StandardCharsets.UTF_8);
        }
        return new String(Objects.requireNonNull(decrypt(Base64Utils.safeUrlBase64Decode(data), key.getBytes(StandardCharsets.UTF_8), ib, algorithm)), StandardCharsets.UTF_8);
    }

    public static byte[] decrypt(byte[] data, byte[] key, byte[] iv, String algorithm) {
        try {

            SecretKeySpec keySpec = new SecretKeySpec(key, "AES");
            Cipher cipher = Cipher.getInstance(algorithm);
            if (iv != null) {
                cipher.init(Cipher.DECRYPT_MODE, keySpec, new IvParameterSpec(iv));
            } else {
                cipher.init(Cipher.DECRYPT_MODE, keySpec);
            }
            return cipher.doFinal(data);
        } catch (Exception e) {
            log.error("AES decrypt error", e);
        }
        return null;
    }


    public static String encryptHex(String data) {
        return encryptHex(data, KEY, IV, ALGORITHM);
    }

    public static String encryptHex(String data, String key) {
        return encryptHex(data, key, ALGORITHM);
    }

    public static String encryptHex(String data, String key, String algorithm) {
        return encryptHex(data, key, null, ALGORITHM);
    }

    public static String encryptHex(String data, String key, String iv, String algorithm) {
        try {
            SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES");
            Cipher cipher = Cipher.getInstance(algorithm);
            if (iv != null) {
                cipher.init(Cipher.ENCRYPT_MODE, keySpec, new IvParameterSpec(iv.getBytes(StandardCharsets.UTF_8)));
            } else {
                cipher.init(Cipher.ENCRYPT_MODE, keySpec);
            }
            return parseByte2HexStr(cipher.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            log.error("AES encrypt error", e);
        }
        return null;
    }


    public static String decryptHex(String data) {
        return decryptHex(data, KEY, IV, ALGORITHM);
    }

    public static String decryptHex(String data, String key) {
        return decryptHex(data, key, ALGORITHM);
    }

    public static String decryptHex(String data, String key, String algorithm) {
        return decryptHex(data, key, null, algorithm);
    }

    public static String decryptHex(String data, String key, String iv, String algorithm) {
        try {
            SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES");
            Cipher cipher = Cipher.getInstance(algorithm);
            if (iv != null) {
                cipher.init(Cipher.DECRYPT_MODE, keySpec, new IvParameterSpec(iv.getBytes(StandardCharsets.UTF_8)));
            } else {
                cipher.init(Cipher.DECRYPT_MODE, keySpec);
            }
            return new String(cipher.doFinal(parseHexStr2Byte(data)));
        } catch (Exception e) {
            log.error("aes解密失败：{}", data);
        }
        return null;
    }

    /**
     * 将16进制转换为二进制
     *
     * @param hexStr
     * @return
     */
    public static byte[] parseHexStr2Byte(String hexStr) {
        if (hexStr.isEmpty()) {
            return null;
        }
        byte[] result = new byte[hexStr.length() / 2];
        for (int i = 0; i < hexStr.length() / 2; i++) {
            int high = Integer.parseInt(hexStr.substring(i * 2, i * 2 + 1), 16);
            int low = Integer.parseInt(hexStr.substring(i * 2 + 1, i * 2 + 2), 16);
            result[i] = (byte) (high * 16 + low);
        }
        return result;
    }


    /**
     * 将二进制转换成16进制
     *
     * @param buf
     * @return
     */
    public static String parseByte2HexStr(byte buf[]) {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < buf.length; i++) {
            String hex = Integer.toHexString(buf[i] & 0xFF);
            if (hex.length() == 1) {
                hex = '0' + hex;
            }
            sb.append(hex.toUpperCase());
        }
        return sb.toString();
    }

    public static String encode(String data, String base64Key) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
        final Key dataKey = new SecretKeySpec(Base64Utils.safeUrlBase64Decode(base64Key), "AES");

        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, dataKey);
        byte[] encryptData = cipher.doFinal(data.getBytes());
        return Base64.encodeBase64String(encryptData).replaceAll("\r", "").replaceAll("\n", "");
    }

}
