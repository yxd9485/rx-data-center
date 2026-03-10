package com.rxzh.data.api.jd;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/5/28 10:55
 */
public interface JdService {

    void queryToken(String code,String state);

    void queryRefreshToken();
}
