package com.rxzh.data.api.baidu;

import com.rxzh.data.dto.baidu.AuthCodeReq;

import javax.servlet.http.HttpServletResponse;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/7 14:56
 */
public interface BaiduService {

    void queryAuthCode(AuthCodeReq authCodeReq, HttpServletResponse response);

    void queryRefreshToken();

    void queryAccountInfo();


}
