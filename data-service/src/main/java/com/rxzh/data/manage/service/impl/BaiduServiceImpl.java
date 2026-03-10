package com.rxzh.data.manage.service.impl;

import com.rxzh.data.api.baidu.BaiduService;
import com.rxzh.data.dto.baidu.*;
import com.rxzh.data.manage.config.NacosConfigConfiguration;
import com.rxzh.data.manage.enums.CanlPipEnum;
import com.rxzh.data.manage.enums.media.BaiduRespCodeEnum;
import com.rxzh.data.manage.http.HttpInvoke;
import com.rxzh.data.persist.dao.rx.data.model.ThirdTokenConfig;
import com.rxzh.data.persist.service.ThirdTokenConfigPersistService;
import com.rxzh.data.utils.DateUtils;
import com.rxzh.data.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/7 14:56
 */
@Service
@Slf4j
public class BaiduServiceImpl implements BaiduService {

    @Autowired
    private ThirdTokenConfigPersistService thirdTokenConfigPersistService;

    @Autowired
    private NacosConfigConfiguration nacosConfigConfiguration;

    @Autowired
    private HttpInvoke httpInvoke;

    @Override
    public void queryAuthCode(AuthCodeReq authCodeReq, HttpServletResponse response) {
        log.info("获取百度token请求参数->{}", JsonUtils.toJson(authCodeReq));
        try {
            AuthTokenReq authTokenReq = new AuthTokenReq();
            authTokenReq.setAppId(nacosConfigConfiguration.getBdAppId());
            authTokenReq.setAuthCode(authCodeReq.getAuthCode());
            authTokenReq.setSecretKey(nacosConfigConfiguration.getBdAppSecret());
            authTokenReq.setGrantType("auth_code");
            authTokenReq.setUserId(authCodeReq.getUserId());
            String res = httpInvoke.postJson(nacosConfigConfiguration.getBdTokenUrl(), null, JsonUtils.toJson(authTokenReq));
            AuthTokenRes obj = JsonUtils.toObj(res, AuthTokenRes.class);
            if (ObjectUtils.isEmpty(obj) || ObjectUtils.isEmpty(obj.getData())) {
                response.getWriter().write("fail");
                return;
            }
            AuthTokenRes.AuthToken data = obj.getData();
            ThirdTokenConfig thirdTokenConfig = new ThirdTokenConfig();
            thirdTokenConfig.setAccessToken(data.getAccessToken());
            thirdTokenConfig.setRefreshToken(data.getRefreshToken());
            thirdTokenConfig.setExpiresIn(data.getExpiresIn().toString());
            thirdTokenConfig.setRefreshExpiresIn(data.getRefreshExpiresIn().toString());
            thirdTokenConfig.setTokenType(JsonUtils.toJson(data.getScope()));
            thirdTokenConfig.setToken(authCodeReq.getAuthCode());
            thirdTokenConfig.setAccountRole(data.getOpenId());

            OauthUserInfoReq oauthUserInfoReq = new OauthUserInfoReq();
            oauthUserInfoReq.setOpenId(data.getOpenId());
            oauthUserInfoReq.setAccessToken(data.getAccessToken());
            oauthUserInfoReq.setUserId(authCodeReq.getUserId().toString());
            String re = httpInvoke.postJson(nacosConfigConfiguration.getBdOAuthUserUrl(), null, JsonUtils.toJson(oauthUserInfoReq));
            OauthUserInfoRes oath = JsonUtils.toObj(re, OauthUserInfoRes.class);
            if (!ObjectUtils.isEmpty(oath) && oath.getCode() == 0 && !ObjectUtils.isEmpty(oath.getData())) {
                OauthUserInfoRes.OauthUserInfo data1 = oath.getData();
                thirdTokenConfig.setAccountName(data1.getMasterName());
            }
            ThirdTokenConfig updateThirdTokenConfig = thirdTokenConfigPersistService.selectByAccountId(CanlPipEnum.BD.name(), authCodeReq.getUserId().toString());
            if (ObjectUtils.isEmpty(updateThirdTokenConfig)) {
                thirdTokenConfig.setClientId(nacosConfigConfiguration.getBdAppId());
                thirdTokenConfig.setCanlPip(CanlPipEnum.BD.name());
                thirdTokenConfig.setAccountId(authTokenReq.getUserId().toString());
                thirdTokenConfigPersistService.insertSelective(thirdTokenConfig);
            } else {
                thirdTokenConfig.setId(updateThirdTokenConfig.getId());
                thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfig);
            }
            response.getWriter().write("success");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void queryRefreshToken() {
        log.info("刷新token");
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigPersistService.selectByExample(CanlPipEnum.BD.name());
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return;
        }
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            RefreshTokenReq refreshTokenReq = new RefreshTokenReq();
            refreshTokenReq.setAppId(nacosConfigConfiguration.getBdAppId());
            refreshTokenReq.setRefreshToken(thirdTokenConfig.getRefreshToken());
            refreshTokenReq.setSecretKey(nacosConfigConfiguration.getBdAppSecret());
            refreshTokenReq.setUserId(Long.parseLong(thirdTokenConfig.getAccountId()));
            String res = httpInvoke.postJson(nacosConfigConfiguration.getBdRefreshTokenUrl(), null, JsonUtils.toJson(refreshTokenReq));
            AuthTokenRes obj = JsonUtils.toObj(res, AuthTokenRes.class);
            if (ObjectUtils.isEmpty(obj) || ObjectUtils.isEmpty(obj.getData())) {
                continue;
            }
            if (!Objects.equals(obj.getCode(), BaiduRespCodeEnum.SUCCESS.getCode())){
                log.error("百度账号[{}]token刷新失败,响应:[{}]",thirdTokenConfig.getAccountId(), res);
            }
            AuthTokenRes.AuthToken data = obj.getData();
            thirdTokenConfig.setAccessToken(data.getAccessToken());
            thirdTokenConfig.setRefreshToken(data.getRefreshToken());
            thirdTokenConfig.setExpiresIn(data.getExpiresIn().toString());
            thirdTokenConfig.setRefreshExpiresIn(data.getRefreshExpiresIn().toString());
            thirdTokenConfig.setAccountRole(data.getOpenId());
            thirdTokenConfig.setUpdateTime(DateUtils.localDateNow());
            thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfig);
        }


    }

    @Override
    public void queryAccountInfo() {
        log.info("查询账户信息");



    }
}
