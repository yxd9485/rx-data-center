package com.rxzh.data.api.kuaishou;

import javax.servlet.http.HttpServletResponse;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/17 09:43
 */
public interface KuaiShouService {

    void queryAuthToken(String authCode, HttpServletResponse response);

    void queryRefreshToken();

    void queryAccountInfo();

    void queryReport(String type);


}
