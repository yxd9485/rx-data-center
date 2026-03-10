package com.rxzh.data.api.gudiantong;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/14 11:26
 */
public interface GdtDataService {

    void queryToken();

    void queryAuthorizationCode(String authorizationCode);

    /**
     * 查询组织下广告账户信息
     */
    void queryOrganizationAccount();

    /**
     * 查询钱包
     */
    void queryWallet();

    /**
     * 查询日报表
     */
    void queryDailyReports(String type);
    /**
     * 创建人群
     */
    void creatCustomAudiences();









}
