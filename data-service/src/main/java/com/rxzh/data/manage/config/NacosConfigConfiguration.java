package com.rxzh.data.manage.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/10/1 14:24
 */
@RefreshScope
@Configuration(value = "nacosConfigConfiguration")
@Getter
public class NacosConfigConfiguration implements Serializable {

    private static final long serialVersionUID = 1L;


    @Value("${rx-url.gdt_authorization_url:}")
    private String gdtAuthorizationUrl;

    @Value("${qtt.qtt-token-url:}")
    private String qttTokenUrl;

    @Value("${qtt.client-id:}")
    private String qttClientId;

    @Value("${qtt.refresh_token:}")
    private String qttRefreshToken;

    @Value("${qtt.advertiser-url:}")
    private String advertiserUrl;

    @Value("${qtt.account-info-url:}")
    private String accountInfoUrl;

    @Value("${qtt.account_fund_url:}")
    private String qttAccountFundUrl;

    @Value("${qtt.account_report_url:}")
    private String qttAccountReportUrl;

    @Value("${qtt.cos_url:}")
    private String qttCosUrl;

    @Value("${qtt.sts_url:}")
    private String qttStsUrl;


    @Value("${gdt.client-id:}")
    private String gdtClientId;

    @Value("${gdt.client-secret:}")
    private String gdtClientSecret;

    @Value("${gdt.refresh-token:}")
    private String gdtRefreshToken;

    @Value("${gdt.token-url:}")
    private String gdtTokenUrl;

    @Value("${gdt.organization_account_relation_url:}")
    private String gdtOrganizationAccountUrl;

    @Value("${gdt.wallet_url:}")
    private String gdtWalletUrl;

    @Value("${gdt.daily_balance_url:}")
    private String gdtDailyBalanceUrl;

    @Value("${gdt.daily_reports_url:}")
    private String gdtDailyReportsUrl;

    @Value("${vivo.token-url:}")
    private String vivoTokenUrl;

    @Value("${vivo.client-id:}")
    private String vivoClientId;

    @Value("${vivo.client-secret:}")
    private String vivoClientSecret;

    @Value("${vivo.auth-token-url:}")
    private String vivoAuthTokenUrl;

    @Value("${vivo.account-agent-fetch-url:}")
    private String accountAgentFetchUrl;
    /**
     * 查询二代下属广告主 url
     */
    @Value("${vivo.account-advertiser-url:}")
    private String accountAdvertiserUrl;

    @Value("${vivo.account-balance-url:}")
    private String accountBalanceUrl;


    @Value("${vivo.account-fetch-url:}")
    private String accountFetchUrl;

    /**
     * 查询账户资金url
     */
    @Value("${vivo.account-fetchzj-url:}")
    private String accountFetchzjUrl;

    @Value("${vivo.query-transfers-url:}")
    private String queryTransfersUrl;

    @Value("${vivo.query-founds-url:}")
    private String queryFoundsUrl;

    @Value("${vivo.query-adstatement-url:}")
    private String queryAdstatementUrl;

    @Value("${vivo.upload-url:}")
    private String vivoUploadUrl;

    @Value("${vivo.create-url:}")
    private String vivoCreateUrl;

    @Value("${vivo.query-url:}")
    private String vivoQueryUrl;

    @Value("${vivo.update-url:}")
    private String vivoUpdateUrl;

    @Value("${jl.app-id:}")
    private String jlAppId;

    @Value("${jl.app-secret:}")
    private String jlAppSecret;

    @Value("${jl.token-url:}")
    private String jlTokenUrl;

    @Value("${jl.refresh_url:}")
    private String jlRefreshUrl;

    @Value("${jl.oauth_advertiser_url:}")
    private String jlAdvertiserUrl;

    @Value("${jl.customer_center_url:}")
    private String jlCustomerUrl;

    /**
     * 查询账户信息url
     */
    @Value("${jl.customer_agent_url:}")
    private String jlCustomerAgentUrl;

    @Value("${jl.report_advertiser_url:}")
    private String jlReportAdvertiserUrl;


    @Value("${bd.app_id:}")
    private String bdAppId;

    @Value("${bd.app_secret:}")
    private String bdAppSecret;

    @Value("${bd.token_url:}")
    private String bdTokenUrl;

    @Value("${bd.refresh_token_url:}")
    private String bdRefreshTokenUrl;

    @Value("${bd.oauth_userinfo_url:}")
    private String bdOAuthUserUrl;


    @Value("${ks.app_id:}")
    private String ksAppId;

    @Value("${ks.app_secret:}")
    private String ksAppSecret;


    @Value("${ks.authorize_token_url:}")
    private String ksAuthorizeTokenUrl;


    @Value("${ks.refresh_token_url:}")
    private String ksRefreshTokenUrl;

    @Value("${ks.approval_url:}")
    private String ksApprovalUrl;


    @Value("${ks.advertiser_url:}")
    private String ksAdvertiserUrl;


    @Value("${ks.report_url:}")
    private String ksReportUrl;


    @Value("${honor.token_url:}")
    private String honorTokenUrl;

    @Value("${honor.customer_url:}")
    private String honorCustomerUrl;

    @Value("${honor.customer_report_url:}")
    private String honorCustomerReportUrl;

    @Value("${jd.access_token_url:}")
    private String jdAccessTokenUrl;

    @Value("${jd.refresh_token_url:}")
    private String jdRefreshTokenUrl;

    @Value("${oppo.domain:}")
    private String oppoDomain;

    @Value("${oppo.query_ad_data_path:}")
    private String oppoQueryAdDataPath;

    @Value("${aliyun.oss_endpoint}")
    private String endpoint;

    @Value("${aliyun.oss_accessKeyId}")
    private String accessKeyId;

    @Value("${aliyun.oss_accessKeySecret}")
    private String accessKeySecret;

    @Value("${aliyun.oss_bucketName}")
    private String bucketName;


}
