package com.rxzh.data.utils;

import org.apache.commons.compress.utils.Lists;

import javax.servlet.ServletInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.MessageFormat;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/9/27 20:41
 */
public class StringUtils {
    private static Pattern humpPattern = Pattern.compile("[A-Z]");

    /**
     * 是否为空或空串
     *
     * @param arg 源字符串
     * @return 是否空或空串
     */
    public static boolean isBlank(String arg) {
        return arg == null || arg.isEmpty() || arg.equals("{}") || arg.equals("null");
    }

    /**
     * 是否不为空且不为空串
     *
     * @param arg
     * @return
     */
    public static boolean isNotBlank(String arg) {
        return !isBlank(arg);
    }

    /**
     * 是否为空或空串或空白符
     */
    public static boolean isTrimBlank(String arg) {
        return arg == null || arg.isEmpty() || arg.trim().isEmpty();
    }

    /**
     * 对象转字符串
     */
    public static String obj2str(Object o) {
        return obj2str(o, null);
    }

    /**
     * 对象转字符串
     */
    public static String obj2str(Object o, String defValue) {
        if (o == null) {
            return defValue;
        }
        if (o instanceof String) {
            if ("null".equals(o) || "'null'".equals(o) || "NULL".equals(o) || "'NULL'".equals(o)) {
                return defValue;
            }
            return (String) o;
        } else {
            return o.toString();
        }
    }

    /**
     * 字符串拼接
     */
    public static String joinStr(String joinChar, String... args) {
        return String.join(joinChar, args);
    }

    /**
     * 字符串拼接
     */
    public static String joinStr(String joinChar, List<String> args) {
        if (args == null || args.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String arg : args) {
            if (sb.length() > 0) {
                sb.append(joinChar);
            }
            sb.append(arg);
        }
        return sb.toString();
    }

    /**
     * 字符串拼接
     */
    public static String joinStr(String joinChar, Collection<String> args) {
        if (args == null || args.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String arg : args) {
            if (sb.length() > 0) {
                sb.append(joinChar);
            }
            sb.append(arg);
        }
        return sb.toString();
    }

    /**
     * 格式化字符串，格式：hi,{0} hello world {1}, welcome {0}
     */
    public static String formatString(String str, Object... args) {
        return MessageFormat.format(str, args);
    }

    public static String md5(String str) {
        byte[] secretBytes = null;
        try {
            secretBytes = MessageDigest.getInstance("md5").digest(str.getBytes());
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("没有这个md5算法！");
        }
        String md5code = new BigInteger(1, secretBytes).toString(16);
        int length = md5code.length();
        for (int i = 0; i < 32 - length; i++) {
            md5code = "0" + md5code;
        }
        return md5code;
    }

    public static String buildQueryString(String uri, Map<String, String[]> paramMap, String charset) {
        if (paramMap == null || paramMap.isEmpty()) {
            return uri;
        }
        if (charset == null) {
            charset = StandardCharsets.UTF_8.name();
        }
        StringBuilder sb = new StringBuilder(uri);
        int index = 1;
        for (Map.Entry<String, String[]> param : paramMap.entrySet()) {
            if (index == 1 && !uri.contains("?")) {
                sb.append("?");
            } else {
                sb.append("&");
            }
            try {
                sb.append(URLEncoder.encode(param.getKey(), charset));
                sb.append("=");
                String[] values = param.getValue();
                if (values != null && values.length > 0) {
                    String value = values.length == 1 ? values[0] : JsonUtils.toJson(values);
                    sb.append(URLEncoder.encode(value, charset));
                }
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            index++;
        }
        return sb.toString();
    }


    /**
     * 驼峰转下划线
     *
     * @param str 驼峰字符串
     * @return 下划线字符串
     */
    public static String humpToLine(String str) {
        Matcher matcher = humpPattern.matcher(str);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(sb, "_" + matcher.group(0).toLowerCase());
        }
        matcher.appendTail(sb);
        return sb.toString();
    }


    /**
     * 将 Stream 转成字符串
     * @param inputStream
     * @return
     */
    public static String convertServletInputStreamToString(ServletInputStream inputStream) {
        StringBuilder stringBuilder = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine())!= null) {
                stringBuilder.append(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return stringBuilder.toString();
    }

    public static void main(String[] args) {
        List<String> list = Lists.newArrayList();
        list.add("a");
        list.add("b");
        System.out.println(String.join(",",list));
    }

}
