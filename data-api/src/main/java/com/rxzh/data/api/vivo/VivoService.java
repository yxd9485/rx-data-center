package com.rxzh.data.api.vivo;

import com.rxzh.data.dto.base.BaseResponse;
import com.rxzh.data.dto.dmp.*;
import com.rxzh.data.dto.vivo.*;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/17 17:39
 */
public interface VivoService {

    void queryOauthToken(String code,String state);

    /**
     * 获取 vivo token
     * 
     * @param vivoTokenReq
     */
    void queryToken(VivoTokenReq vivoTokenReq);

    /**
     * 查询账号余额信息
     */
    void queryAccountBalance();

    /**
     * 获取二代广告主下的信息
     */
    void queryAdvertiser();

    /**
     * 获取二代账号余额
     */
    TwoAccountRes.TwoAccount queryTwoAccount(String token, String advertiserId);


    /**
     * 获取一代账户信息
     * @return
     */
    OneAccountRes.OneAccount queryOneAccount();

    /**
     * 获取一代账户下广告主的信息
     */
    void queryOneAdvertiser();


    /**
     * 获取 子账户每日流水
     * @param vivoFinanceLogReq
     * @return
     */
    void queryPageFinance(VivoQueryFoundsReq vivoFinanceLogReq);

    /**
     * 查询二代账户下流水 与 子账户每日流水 补全
     */
    void queryTwoPageFinance(VivoQueryTransfersReq vivoQueryTransfersReq);


    void callBackReport(String type);

    BaseResponse<String> upload(CrowdBagUploadRequest crowdBagUploadRequest);


    BaseResponse<CrowdBagDTO> create(CrowdBagCreateRequest crowdBagCreateRequest,String accountId);


    BaseResponse<CrowdBagQueryDTO> query(CrowdBagQueryRequest crowdBagQueryRequest);


    BaseResponse<CrowdBagDTO> update(CrowdBagUpdateRequest crowdBagUpdateRequest);

    void v2QueryOauthToken(String code, String state, String requestId);
}
