package com.rxzh.data.utils;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/20 15:08
 */
public class URLUtils {
    public static String trimUrlToCallback(String url) {
        if (url == null) {
            return null;
        }
        int callbackIndex = url.indexOf("callback=");
        if (callbackIndex == -1) {
            return url;
        }
        // 找到 callback 参数之后的第一个 & 符号的位置
        int nextAmpersandIndex = url.indexOf("&", callbackIndex);
        if (nextAmpersandIndex == -1) {
            // 如果没有后续的 & 符号，说明 callback 是最后一个参数，直接返回原 URL
            return url;
        }
        // 截取从 URL 开头到 & 符号之前的部分
        return url.substring(0, nextAmpersandIndex);
    }
    public static void main(String[] args) {
        String originalUrl = "http://ad.toutiao.com/track/activate/?callback=B.NXtun94G8yc8CfkUQIodGgvUqdAQe8qV9rtpqikmedULRVOffVHT0Iekm5HeeRjgRRVMPYgAbznbHT0rTUC4vsbPs3wAyfH95Cwcf3pzHOsoNfdskVUdbO2pkZH5pSTtYOnScCbhdOhVeGKPJCJXQo7B&os=0&muid=";
        String trimmedUrl = trimUrlToCallback(originalUrl);
        System.out.println("截取后的 URL: " + trimmedUrl);
    }
}
