package com.rxzh.data.utils;

import java.nio.charset.StandardCharsets;

public class Base64Utils {

    private static final char[] BASE64_ENCODE_CHARS = new char[]{'A', 'B', 'C', 'D',
            'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q',
            'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd',
            'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q',
            'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3',
            '4', '5', '6', '7', '8', '9', '+', '/'};


    private static final byte[] BASE64_DECODE_CHARS = new byte[]{-1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59,
            60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9,
            10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1,
            -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37,
            38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1,
            -1, -1};

    /**
     * bese64加密
     *
     * @param data 加密数据
     * @return 密文
     */
    public static String encode(byte[] data) {
        StringBuilder sb = new StringBuilder();
        int len = data.length;
        int i = 0;
        int b1, b2, b3;
        while (i < len) {
            b1 = data[i++] & 0xff;
            if ( i == len ) {
                sb.append(BASE64_ENCODE_CHARS[b1 >>> 2]);
                sb.append(BASE64_ENCODE_CHARS[(b1 & 0x3) << 4]);
                sb.append("==");
                break;
            }
            b2 = data[i++] & 0xff;
            int temp = ((b1 & 0x03) << 4) | ((b2 & 0xf0) >>> 4);
            if ( i == len ) {
                sb.append(BASE64_ENCODE_CHARS[b1 >>> 2]);
                sb.append(BASE64_ENCODE_CHARS[temp]);
                sb.append(BASE64_ENCODE_CHARS[(b2 & 0x0f) << 2]);
                sb.append("=");
                break;
            }
            b3 = data[i++] & 0xff;
            sb.append(BASE64_ENCODE_CHARS[b1 >>> 2]);
            sb.append(BASE64_ENCODE_CHARS[temp]);
            sb.append(BASE64_ENCODE_CHARS[((b2 & 0x0f) << 2)
                    | ((b3 & 0xc0) >>> 6)]);
            sb.append(BASE64_ENCODE_CHARS[b3 & 0x3f]);
        }
        return sb.toString();
    }

    /**
     * bese64加密解密
     *
     * @param str 密文
     * @return 解密数据
     */
    public static byte[] decode(String str) {
        StringBuilder sb = new StringBuilder();
        byte[] data = str.getBytes(StandardCharsets.US_ASCII);
        int len = data.length;
        int i = 0;
        int b1, b2, b3, b4;
        while (i < len) {
            do {
                b1 = BASE64_DECODE_CHARS[data[i++]];
            } while (i < len && b1 == -1);
            if ( b1 == -1 ) {
                break;
            }
            do {
                b2 = BASE64_DECODE_CHARS[data[i++]];
            } while (i < len && b2 == -1);
            if ( b2 == -1 ) {
                break;
            }
            sb.append((char) ((b1 << 2) | ((b2 & 0x30) >>> 4)));
            do {
                b3 = data[i++];
                if ( b3 == 61 ) {
                    return sb.toString().getBytes(StandardCharsets.ISO_8859_1);
                }
                b3 = BASE64_DECODE_CHARS[b3];
            } while (i < len && b3 == -1);
            if ( b3 == -1 ) {
                break;
            }
            sb.append((char) (((b2 & 0x0f) << 4) | ((b3 & 0x3c) >>> 2)));

            do {
                b4 = data[i++];
                if ( b4 == 61 ) {
                    return sb.toString().getBytes(StandardCharsets.ISO_8859_1);
                }
                b4 = BASE64_DECODE_CHARS[b4];
            } while (i < len && b4 == -1);
            if ( b4 == -1 ) {
                break;
            }
            sb.append((char) (((b3 & 0x03) << 6) | b4));
        }
        return sb.toString().getBytes(StandardCharsets.ISO_8859_1);
    }

    /**
     * url的base64加密
     *
     * @param data 加密数据
     * @return 密文
     */
    public static String safeUrlBase64Encode(byte[] data) {
        String encodeBase64 = encode(data);
        String safeBase64Str = encodeBase64.replace('+', '-');
        safeBase64Str = safeBase64Str.replace('/', '_');
        safeBase64Str = safeBase64Str.replaceAll("=", "");
        return safeBase64Str;

    }

    /**
     * url的base64解密
     *
     * @param safeBase64Str 加密字段
     * @return 解密数据
     */
    public static byte[] safeUrlBase64Decode(final String safeBase64Str) {
        String base64Str = safeBase64Str.replace('-', '+');
        base64Str = base64Str.replace('_', '/');
        base64Str = completeStr(base64Str);
        return decode(base64Str);
    }

    /**
     * 补齐字符
     *
     * @param base64Str 字符串
     * @return 补齐字符串
     */
    public static String completeStr(String base64Str) {
        int mod4 = base64Str.length() % 4;
        if ( mod4 > 0 ) {
            base64Str = base64Str + "====".substring(mod4);
        }
        return base64Str;
    }

}
