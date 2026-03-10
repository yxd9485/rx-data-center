package com.rxzh.data.api.juliang;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/11 15:27
 */
public interface JuliangService {

    void callBackAuthCode(String uid, String appId, String materialAuthStatus, String state, String authCode);

    /**
     * 获取巨量token
     */
    void queryToken();
    /**
     * 巨量刷新token
     */
    void queryRefreshToken();

    /**
     * 获取授权账户信息
     */
    void queryAccountInfo();

    /**
     * 获取代理信息
     */
    void queryAgentInfo();


    void queryAdvertiserReport(String type);











}
