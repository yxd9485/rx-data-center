package com.rxzh.data.manage.service.impl;

import com.rxzh.data.api.kuaishou.KuaiShouService;
import com.rxzh.data.constant.DateConstant;
import com.rxzh.data.dto.kuaishou.*;
import com.rxzh.data.manage.config.NacosConfigConfiguration;
import com.rxzh.data.manage.enums.CanlPipEnum;
import com.rxzh.data.manage.enums.DateEnum;
import com.rxzh.data.manage.http.HttpInvoke;
import com.rxzh.data.persist.dao.rx.data.model.KsAccountInfo;
import com.rxzh.data.persist.dao.rx.data.model.KsReport;
import com.rxzh.data.persist.dao.rx.data.model.ReportMediaAccountDay;
import com.rxzh.data.persist.dao.rx.data.model.ThirdTokenConfig;
import com.rxzh.data.persist.service.*;
import com.rxzh.data.utils.DateUtils;
import com.rxzh.data.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/17 09:43
 */
@Service
@Slf4j
public class KuaiShouServiceImpl implements KuaiShouService {

    @Autowired
    private ReportMediaPersistService reportMediaPersistService;

    @Autowired
    private AmountInfoPersistService amountInfoPersistService;

    @Autowired
    private ThirdTokenConfigPersistService thirdTokenConfigPersistService;

    @Autowired
    private KsAccountInfoPersistService ksAccountInfoPersistService;

    @Autowired
    private KsReportPersistService ksReportPersistService;

    @Autowired
    private HttpInvoke httpInvoke;

    @Autowired
    private NacosConfigConfiguration nacosConfigConfiguration;


    @Override
    public void queryAuthToken(String authCode, HttpServletResponse response) {
        log.info("获取token验证");
        try {
            AuthorizeTokenReq authorizeTokenReq = new AuthorizeTokenReq();
            authorizeTokenReq.setAppId(Long.parseLong(nacosConfigConfiguration.getKsAppId()));
            authorizeTokenReq.setSecret(nacosConfigConfiguration.getKsAppSecret());
            authorizeTokenReq.setAuthCode(authCode);
            String res = httpInvoke.postJson(nacosConfigConfiguration.getKsAuthorizeTokenUrl(), null, JsonUtils.toJsonSnake(authorizeTokenReq));
            AuthorizeTokenRes objSnake = JsonUtils.toObjSnake(res, AuthorizeTokenRes.class);
            if (ObjectUtils.isEmpty(objSnake) || ObjectUtils.isEmpty(objSnake.getData()) || objSnake.getCode() != 0) {
                response.getWriter().write("fail");
                return;
            }
            AuthorizeTokenRes.AuthorizeToken data = objSnake.getData();
            ThirdTokenConfig thirdTokenConfig = new ThirdTokenConfig();
            thirdTokenConfig.setAccountRole(data.getApprovalType().toString());
            thirdTokenConfig.setAccessToken(data.getAccessToken());
            thirdTokenConfig.setRefreshToken(data.getRefreshToken());
            thirdTokenConfig.setExpiresIn(data.getAccessTokenExpiresIn().toString());
            thirdTokenConfig.setRefreshExpiresIn(data.getRefreshTokenExpiresIn().toString());
            thirdTokenConfig.setToken(authCode);
            ThirdTokenConfig updateThirdTokenConfig = thirdTokenConfigPersistService.selectByAccountId(CanlPipEnum.KS.name(), data.getUserId().toString());
            if (ObjectUtils.isEmpty(updateThirdTokenConfig)) {
                thirdTokenConfig.setAccountId(data.getUserId().toString());
                thirdTokenConfig.setCanlPip(CanlPipEnum.KS.name());
                thirdTokenConfig.setClientId(nacosConfigConfiguration.getKsAppId());
                thirdTokenConfig.setTokenType(nacosConfigConfiguration.getKsAppSecret());
                thirdTokenConfigPersistService.insertSelective(thirdTokenConfig);
            } else {
                thirdTokenConfig.setId(updateThirdTokenConfig.getId());
                thirdTokenConfig.setUpdateTime(DateUtils.localDateNow());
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
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigPersistService.selectByExample(CanlPipEnum.KS.name());
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return;
        }
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            RefreshTokenReq refreshTokenReq = new RefreshTokenReq();
            refreshTokenReq.setAppId(Long.parseLong(thirdTokenConfig.getClientId()));
            refreshTokenReq.setSecret(thirdTokenConfig.getTokenType());
            refreshTokenReq.setRefreshToken(thirdTokenConfig.getRefreshToken());
            String res = httpInvoke.postJson(nacosConfigConfiguration.getKsRefreshTokenUrl(), null, JsonUtils.toJsonSnake(refreshTokenReq));
            AuthorizeTokenRes objSnake = JsonUtils.toObjSnake(res, AuthorizeTokenRes.class);
            if (ObjectUtils.isEmpty(objSnake) || ObjectUtils.isEmpty(objSnake.getData()) || objSnake.getCode() != 0) {
                continue;
            }
            AuthorizeTokenRes.AuthorizeToken data = objSnake.getData();
            thirdTokenConfig.setAccessToken(data.getAccessToken());
            thirdTokenConfig.setRefreshToken(data.getRefreshToken());
            thirdTokenConfig.setExpiresIn(data.getAccessTokenExpiresIn().toString());
            thirdTokenConfig.setRefreshExpiresIn(data.getRefreshTokenExpiresIn().toString());
            thirdTokenConfig.setUpdateTime(DateUtils.localDateNow());
            thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfig);
        }

    }

    @Override
    public void queryAccountInfo() {
        log.info("查询账户信息");
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigPersistService.selectByExample(CanlPipEnum.KS.name());
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return;
        }
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            ApprovalReq approvalReq = new ApprovalReq();
            approvalReq.setAppId(Long.parseLong(thirdTokenConfig.getClientId()));
            approvalReq.setSecret(thirdTokenConfig.getTokenType());
            approvalReq.setAccessToken(thirdTokenConfig.getAccessToken());
            approvalReq.setPageNo(0);
            approvalReq.setPageSize(100);
            this.dgAccount(approvalReq, thirdTokenConfig);
        }


    }

    @Override
    public void queryReport(String type) {
        log.info("查询快手报表");
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigPersistService.selectByExample(CanlPipEnum.KS.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            List<KsAccountInfo> ksAccountInfos = ksAccountInfoPersistService.queryByParentId(thirdTokenConfig.getAccountId());
            if (CollectionUtils.isEmpty(ksAccountInfos)) {
                continue;
            }
            for (KsAccountInfo ksAccountInfo : ksAccountInfos) {
                ReportReq reportReq = new ReportReq();
                if (DateEnum.Y_DAY.name().equals(type)) {
                    reportReq.setStartDate(DateUtils.getPreviousDateStr(3, DateConstant.NORM_DATE_PATTERN));
                    reportReq.setEndDate(DateUtils.getPreviousDateStr(1, DateConstant.NORM_DATE_PATTERN));
                } else {
                    reportReq.setStartDate(DateUtils.nowStrDate());
                    reportReq.setEndDate(DateUtils.nowStrDate());
                }
                reportReq.setAdvertiserId(ksAccountInfo.getAdvertiserId());
                reportReq.setTemporalGranularity("DAILY");
                reportReq.setPage(0);
                reportReq.setPageSize(100);
                this.dgReport(reportReq, thirdTokenConfig.getAccessToken());
            }
        }

    }

    private void dgReport(ReportReq reportReq, String token) {
        reportReq.setPage(reportReq.getPage() + 1);
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("Access-Token", token);
        String res = httpInvoke.postJson(nacosConfigConfiguration.getKsReportUrl(), httpHeaders, JsonUtils.toJsonSnake(reportReq));
        ReportRes objSnake = JsonUtils.toObjSnake(res, ReportRes.class);
        if (ObjectUtils.isEmpty(objSnake) || ObjectUtils.isEmpty(objSnake.getData()) || objSnake.getCode() != 0) {
            return;
        }
        ReportRes.Report data = objSnake.getData();
        if (data.isEmpty() || CollectionUtils.isEmpty(data.getDetails())) {
            return;
        }
        List<ReportRes.KsReportItem> details = data.getDetails();
        for (ReportRes.KsReportItem item : details) {
            KsReport ksReport = new KsReport();
            BeanUtils.copyProperties(item, ksReport);
            ksReport.setStatDate(DateUtils.formatDate(item.getStatDate(), DateConstant.NORM_DATE_PATTERN));
            ksReport.setTbDate(DateUtils.strTranLocalData(item.getStatDate()+" 00:00:00",DateConstant.NORM_DATETIME_PATTERN));
            ksReport.setAdvertiserId(reportReq.getAdvertiserId());
            ksReport.setShowCount(item.getShow());
            ksReport.setLikeClick(item.getLike());
            ksReport.setConversionNum(item.getConversionNum());
            KsReport updateKsReport = ksReportPersistService.queryByAccountId(ksReport.getStatDate(), reportReq.getAdvertiserId());
            if (ObjectUtils.isEmpty(updateKsReport)) {
                ksReportPersistService.insertSelective(ksReport);
            } else {
                ksReport.setId(updateKsReport.getId());
                ksReport.setUpdateTime(DateUtils.localDateNow());
                ksReportPersistService.updateByPrimaryKeySelective(ksReport);
            }
            this.buildKSMediaReport(ksReport);
        }
        this.dgReport(reportReq, token);
    }

    @Async
    public void buildKSMediaReport(KsReport ksReport) {
        try {
            ReportMediaAccountDay reportMediaAccountDay = new ReportMediaAccountDay();
            reportMediaAccountDay.setChannelId(5);
            reportMediaAccountDay.setAccountId(ksReport.getAdvertiserId().toString());
            reportMediaAccountDay.setTbDate(ksReport.getTbDate());
            reportMediaAccountDay.setConverImpression(ksReport.getShowCount().longValue());
            reportMediaAccountDay.setImpression(ksReport.getAclick().longValue());
            reportMediaAccountDay.setClick(ksReport.getBclick().longValue());
            reportMediaAccountDay.setSpend(ksReport.getCharge());
            reportMediaAccountDay.setActivateCount(ksReport.getActivation().longValue());
            reportMediaAccountDay.setConversion(ksReport.getConversionNum().longValue());
            reportMediaAccountDay.setDownloadStart(ksReport.getDownloadStarted().longValue());
            reportMediaAccountDay.setDownloadCount(ksReport.getDownloadCompleted().longValue());
            reportMediaAccountDay.setInstallCount(ksReport.getDownloadInstalled().longValue());
            ReportMediaAccountDay updateReportMedia = reportMediaPersistService.selectByTimeChannelAcc(ksReport.getTbDate(), 5, reportMediaAccountDay.getAccountId());
            if (ObjectUtils.isEmpty(updateReportMedia)) {
                reportMediaPersistService.insertSelective(reportMediaAccountDay);
            } else {
                reportMediaAccountDay.setId(updateReportMedia.getId());
                reportMediaAccountDay.setUpdateTime(DateUtils.localDateNow());
                reportMediaPersistService.updateByPrimaryKeySelective(reportMediaAccountDay);
            }
        } catch (Exception e) {
            log.info("插入公共报表异常->",e);
        }
    }


    private void dgAccount(ApprovalReq approvalReq, ThirdTokenConfig thirdTokenConfig) {
        approvalReq.setPageNo(approvalReq.getPageNo() + 1);
        String res = httpInvoke.postJson(nacosConfigConfiguration.getKsApprovalUrl(), null, JsonUtils.toJsonSnake(approvalReq));
        ApprovalRes obj = JsonUtils.toObj(res, ApprovalRes.class);
        if (ObjectUtils.isEmpty(obj) || obj.getCode() != 1 || ObjectUtils.isEmpty(obj.getData()) || obj.getData().isEnd()) {
            return;
        }
        if (CollectionUtils.isEmpty(obj.getData().getDetails())) {
            return;
        }
        List<Long> details = obj.getData().getDetails();
        for (Long accountId : details) {
            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.add("Access-Token", approvalReq.getAccessToken());
            AdvertiserReq advertiserReq = new AdvertiserReq();
            advertiserReq.setAdvertiserId(accountId);
            String advRes = httpInvoke.postJson(nacosConfigConfiguration.getKsAdvertiserUrl(), httpHeaders, JsonUtils.toJsonSnake(advertiserReq));
            AdvertiserRes objSnake = JsonUtils.toObjSnake(advRes, AdvertiserRes.class);
            if (ObjectUtils.isEmpty(objSnake) || objSnake.getCode() != 0 || ObjectUtils.isEmpty(objSnake.getData())) {
                continue;
            }
            AdvertiserRes.Advertiser data = objSnake.getData();
            KsAccountInfo ksAccountInfo = new KsAccountInfo();
            ksAccountInfo.setDeliveryType(data.getDeliveryType());
            ksAccountInfo.setEffectFirst(data.getEffectFirst());
            ksAccountInfo.setPrimaryIndustryId(data.getPrimaryIndustryId());
            ksAccountInfo.setIndustryId(data.getIndustryId());
            ksAccountInfo.setIndustryName(data.getIndustryName());
            ksAccountInfo.setUserId(data.getUserId());
            ksAccountInfo.setUserName(data.getUserName());
            ksAccountInfo.setPrimaryIndustryId(data.getPrimaryIndustryId());
            ksAccountInfo.setCorporationName(data.getCorporationName());
            ksAccountInfo.setProductName(data.getProductName());
            KsAccountInfo updateKsAccountInfo = ksAccountInfoPersistService.queryByParAccount(thirdTokenConfig.getAccountId(), accountId);
            if (ObjectUtils.isEmpty(updateKsAccountInfo)) {
                ksAccountInfo.setParentId(thirdTokenConfig.getAccountId());
                ksAccountInfo.setAdvertiserId(accountId);
                ksAccountInfoPersistService.insertSelective(ksAccountInfo);
            } else {
                ksAccountInfo.setId(updateKsAccountInfo.getId());
                ksAccountInfo.setUpdateTime(DateUtils.localDateNow());
                ksAccountInfoPersistService.updateByPrimaryKeySelective(ksAccountInfo);
            }
        }
        dgAccount(approvalReq, thirdTokenConfig);
    }




}
