package com.rxzh.data.manage.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.rxzh.data.api.gudiantong.GdtDataService;
import com.rxzh.data.api.kuaishou.KuaiShouService;
import com.rxzh.data.constant.DateConstant;
import com.rxzh.data.dto.guangdiantong.*;
import com.rxzh.data.manage.cache.RxRedisConfiguration;
import com.rxzh.data.manage.config.NacosConfigConfiguration;
import com.rxzh.data.manage.enums.CanlPipEnum;
import com.rxzh.data.manage.enums.DateEnum;
import com.rxzh.data.manage.http.HttpInvoke;
import com.rxzh.data.persist.dao.rx.data.model.*;
import com.rxzh.data.persist.service.*;
import com.rxzh.data.utils.BigDecimalUtil;
import com.rxzh.data.utils.DateUtils;
import com.rxzh.data.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/14 11:26
 */
@Service
@Slf4j
@DubboService
public class GdtDataServiceImpl implements GdtDataService {


    @Autowired
    private GdtReportInfoPersistService gdtReportInfoPersistService;

    @Autowired
    private AccountRecordPersistService accountRecordPersistService;

    @Autowired
    private GdtAccountInfoPersistService gdtAccountInfoPersistService;

    @Autowired
    private NacosConfigConfiguration nacosConfigConfiguration;

    @Autowired
    private HttpInvoke httpInvoke;

    @Autowired
    private ThirdTokenConfigPersistService thirdTokenConfigPersistService;

    @Autowired
    private ReportMediaPersistService reportMediaPersistService;


    private RedisTemplate<String, Object> rxRedisTemplate;

    @Autowired
    private KuaiShouService kuaiShouService;

    private static final String FILE = "[\"date\",\"retention_count\",\"retention_cost\",\"retention_rate\",\"account_id\",\"view_count\",\"view_user_count\",\"valid_click_count\",\"click_user_count\",\"cpc\",\"ctr\",\"valuable_click_count\",\"valuable_click_cost\",\"valuable_click_rate\",\"cost\",\"conversions_count\",\"conversions_rate\",\"conversions_cost\"]";

    private static final String GROUP_BY = "[\"date\"]";

    @Autowired
    @Qualifier(value = RxRedisConfiguration.REDIS_TEMPLATE_NAME)
    public void setRxRedisTemplate(RedisTemplate<String, Object> rxRedisTemplate) {
        this.rxRedisTemplate = rxRedisTemplate;
    }


    @Override
    public void queryToken() {
        log.info("查询广点通token信息");
        List<ThirdTokenConfig> thirdTokenConfigs =
                thirdTokenConfigPersistService.selectByExample(CanlPipEnum.GDT.name());
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return;
        }
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            String url =
                    nacosConfigConfiguration.getGdtTokenUrl() + "?client_id=" + nacosConfigConfiguration.getGdtClientId()
                            + "&client_secret=" + nacosConfigConfiguration.getGdtClientSecret()
                            + "&grant_type=refresh_token&refresh_token=" + thirdTokenConfig.getRefreshToken();
            String str = httpInvoke.getStr(url, null, null);
            GdtTokenRes objSnake = JsonUtils.toObjSnake(str, GdtTokenRes.class);
            if (ObjectUtils.isEmpty(objSnake) || objSnake.getCode() != 0) {
                continue;
            }
            GdtTokenRes.OAuthTokenData data = objSnake.getData();
            if (ObjectUtils.isEmpty(data)) {
                continue;
            }
            thirdTokenConfig.setAccessToken(data.getAccessToken());
            thirdTokenConfig.setRefreshToken(data.getRefreshToken());
            thirdTokenConfig.setExpiresIn(data.getAccessTokenExpiresIn().toString());
            thirdTokenConfig.setUpdateTime(DateUtils.localDateNow());
            thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfig);
        }
    }

    @Override
    public void queryAuthorizationCode(String authorizationCode) {
        log.info("查询广点通获取authorization_code");
        String url = nacosConfigConfiguration.getGdtTokenUrl() + "?client_id="
                + nacosConfigConfiguration.getGdtClientId() + "&client_secret="
                + nacosConfigConfiguration.getGdtClientSecret() + "&grant_type=authorization_code&authorization_code="
                + authorizationCode + "&redirect_uri=" + nacosConfigConfiguration.getGdtAuthorizationUrl();
        String str = httpInvoke.getStr(url, null, null);
        GdtAuthorizationRes objSnake = JsonUtils.toObjSnake(str, GdtAuthorizationRes.class);
        if (ObjectUtils.isEmpty(objSnake) || objSnake.getCode() != 0) {
            return;
        }
        GdtAuthorizationRes.GdtAuthorization data = objSnake.getData();
        if (ObjectUtils.isEmpty(data)) {
            return;
        }
        GdtAuthorizationRes.AuthorizerInfoItem authorizerInfo = data.getAuthorizerInfo();
        if (ObjectUtils.isEmpty(authorizerInfo)) {
            return;
        }
        ThirdTokenConfig thirdTokenConfig = new ThirdTokenConfig();
        thirdTokenConfig.setClientId(nacosConfigConfiguration.getGdtClientId());
        thirdTokenConfig.setCanlPip(CanlPipEnum.GDT.name());
        thirdTokenConfig.setToken(authorizationCode);
        thirdTokenConfig.setAccountId(authorizerInfo.getAccountId().toString());
        thirdTokenConfig.setAccountRole(authorizerInfo.getAccountName() + ":" + authorizerInfo.getAccountType() + ":"
                + authorizerInfo.getRoleType());
        thirdTokenConfig.setAccessToken(data.getAccessToken());
        thirdTokenConfig.setRefreshToken(data.getRefreshToken());
        thirdTokenConfig.setExpiresIn(data.getAccessTokenExpiresIn().toString());
        thirdTokenConfig.setRefreshExpiresIn(data.getRefreshTokenExpiresIn().toString());
        thirdTokenConfig.setTokenType("" + authorizerInfo.getScopeList());

        ThirdTokenConfig updateThirdToken = thirdTokenConfigPersistService.selectByAccountId(CanlPipEnum.GDT.name(),
                authorizerInfo.getAccountId().toString());
        if (ObjectUtils.isEmpty(updateThirdToken)) {
            thirdTokenConfigPersistService.insertSelective(thirdTokenConfig);
        } else {
            updateThirdToken.setToken(authorizationCode);
            updateThirdToken.setAccessToken(data.getAccessToken());
            updateThirdToken.setRefreshToken(data.getRefreshToken());
            updateThirdToken.setExpiresIn(data.getAccessTokenExpiresIn().toString());
            updateThirdToken.setRefreshExpiresIn(data.getRefreshTokenExpiresIn().toString());
            updateThirdToken.setUpdateTime(DateUtils.localDateNow());
            thirdTokenConfigPersistService.updateByPrimaryKeySelective(updateThirdToken);
        }
    }

    @Override
    public void queryOrganizationAccount() {
        log.info("广点通账户信息");
        List<ThirdTokenConfig> thirdTokenConfigs =
                thirdTokenConfigPersistService.selectByExample(CanlPipEnum.GDT.name());
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return;
        }
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            GdtOrganizationAccountRelationReq req = new GdtOrganizationAccountRelationReq();
            req.setAccessToken(thirdTokenConfig.getAccessToken());
            req.setPage(0);
            req.setPageSize(100);
            req.setPaginationMode("PAGINATION_MODE_NORMAL");
            this.dgOrganizationAccount(req, thirdTokenConfig);
        }

    }

    @Override
    public void queryWallet() {
        log.info("查询钱包信息");
        List<AccountRecord> accountRecords = accountRecordPersistService.selectByExample(CanlPipEnum.GDT.getValue());
        if (CollectionUtils.isEmpty(accountRecords)) {
            return;
        }
        for (AccountRecord accountRecord : accountRecords) {
            GdtAccountInfo gdtAccountInfo = gdtAccountInfoPersistService.selectByAccountId(Long.parseLong(accountRecord.getAccountId()));
            if (ObjectUtils.isEmpty(gdtAccountInfo)) {
                continue;
            }
            ThirdTokenConfig thirdTokenConfig = thirdTokenConfigPersistService.selectByAccountId(CanlPipEnum.GDT.name(), gdtAccountInfo.getParentId());
            String res = httpInvoke.getStr(this.walletUrl(thirdTokenConfig.getAccessToken(), gdtAccountInfo.getAccountId()), null, null);
            GdtWalletRes obj = JsonUtils.toObjSnake(res, GdtWalletRes.class);
            if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0 || ObjectUtils.isEmpty(obj.getData())) {
                continue;
            }
            GdtWalletRes.WalletData data = obj.getData();
            GdtWalletRes.WalletInfoItem walletInfo = data.getWalletInfo();
            if (ObjectUtils.isEmpty(walletInfo)) {
                continue;
            }
            gdtAccountInfo.setWalletId(walletInfo.getWalletId());
            gdtAccountInfo.setWalletName(walletInfo.getWalletName());
            gdtAccountInfo.setBalance(BigDecimalUtil.divide(new BigDecimal(walletInfo.getBalance()), new BigDecimal(100)));
            gdtAccountInfo.setAgencyId(walletInfo.getAgencyId());
            gdtAccountInfo.setAgencyName(walletInfo.getAgencyName());
            gdtAccountInfo.setMdmId(walletInfo.getMdmId());
            gdtAccountInfo.setMdmName(walletInfo.getMdmName());
            gdtAccountInfoPersistService.updateByPrimaryKeySelective(gdtAccountInfo);
        }


    }

    @Override
    public void queryDailyReports(String type) {
        log.info("查询广点通日报表");
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigPersistService.selectByExample(CanlPipEnum.GDT.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            List<GdtAccountInfo> gdtAccountInfos = gdtAccountInfoPersistService.queryByParentId(thirdTokenConfig.getAccountId());
            if (CollectionUtils.isEmpty(gdtAccountInfos)) {
                continue;
            }
            for (GdtAccountInfo gdtAccountInfo : gdtAccountInfos) {
                GdtDailyReportsReq gdtDailyReportsReq = new GdtDailyReportsReq();
                gdtDailyReportsReq.setAccessToken(thirdTokenConfig.getAccessToken());
                gdtDailyReportsReq.setLevel("REPORT_LEVEL_ADVERTISER");
                gdtDailyReportsReq.setAccountId(gdtAccountInfo.getAccountId());
                GdtDailyReportsReq.DateRangeItem dateRangeItem = new GdtDailyReportsReq.DateRangeItem();
                // DateUtils.getPreviousDateStr(1,DateConstant.NORM_DATE_PATTERN)
                if (type.equals(DateEnum.Y_DAY.name())) {
                    dateRangeItem.setStartDate(DateUtils.getPreviousDateStr(3, DateConstant.NORM_DATE_PATTERN));
                    dateRangeItem.setEndDate(DateUtils.getPreviousDateStr(1, DateConstant.NORM_DATE_PATTERN));
                } else {
                    dateRangeItem.setStartDate(DateUtils.nowStrDate());
                    dateRangeItem.setEndDate(DateUtils.nowStrDate());
                }
                gdtDailyReportsReq.setDateRange(JsonUtils.toJsonSnake(dateRangeItem));
                gdtDailyReportsReq.setGroupBy(GROUP_BY);
                GdtDailyReportsReq.OrderByItem orderByItem = new GdtDailyReportsReq.OrderByItem();
                orderByItem.setSortField("date");
                orderByItem.setSortType("DESCENDING");
                gdtDailyReportsReq.setOrderBy(JsonUtils.toJsonSnake(Arrays.asList(orderByItem)));
                gdtDailyReportsReq.setPage(0);
                gdtDailyReportsReq.setPageSize(100);
                this.dgDailyReport(gdtDailyReportsReq);
            }
        }
    }

    @Override
    public void creatCustomAudiences() {

    }

    private void dgDailyReport(GdtDailyReportsReq gdtDailyReportsReq) {
        gdtDailyReportsReq.setPage(gdtDailyReportsReq.getPage() + 1);
        gdtDailyReportsReq.setTimestamp(System.currentTimeMillis() / 1000);
        gdtDailyReportsReq.setNonce(UUID.randomUUID().toString().replace("-", ""));
        String gdtDailyReportsUrl = nacosConfigConfiguration.getGdtDailyReportsUrl() + "?fields=" + FILE;
        Map map = JsonUtils.toObj(JsonUtils.toJsonSnake(gdtDailyReportsReq), Map.class);
        String res = httpInvoke.getStr(gdtDailyReportsUrl, null, map);
        GdtDailyReportsRes objSnake = JsonUtils.toObjSnake(res, GdtDailyReportsRes.class);
        if (ObjectUtils.isEmpty(objSnake) || objSnake.getCode() != 0 || ObjectUtils.isEmpty(objSnake.getData()) || CollectionUtils.isEmpty(objSnake.getData().getList())) {
            return;
        }
        List<GdtDailyReportsRes.ReportRecord> list = objSnake.getData().getList();
        for (GdtDailyReportsRes.ReportRecord reportRecord : list) {
            GdtReportInfo gdtReportInfo = new GdtReportInfo();
            gdtReportInfo.setAccountId(reportRecord.getAccountId());
            gdtReportInfo.setClickUserCount(reportRecord.getClickUserCount());
            gdtReportInfo.setConversionsCost(reportRecord.getConversionsCost());
            gdtReportInfo.setConversionsCount(reportRecord.getConversionsCount());
            gdtReportInfo.setConversionsRate(reportRecord.getConversionsRate());
            gdtReportInfo.setCost(BigDecimalUtil.divide(reportRecord.getCost(), new BigDecimal(100)));
            gdtReportInfo.setCpc(BigDecimalUtil.divide(reportRecord.getCpc(), new BigDecimal(100)));
            gdtReportInfo.setCtr(reportRecord.getCtr());
            gdtReportInfo.setCreateDate(DateUtils.tranDateTime(reportRecord.getDate() + " 00:00:00", DateConstant.NORM_DATETIME_PATTERN));
            gdtReportInfo.setTbDate(DateUtils.strTranLocalData(reportRecord.getDate() + " 00:00:00", DateConstant.NORM_DATETIME_PATTERN));
            gdtReportInfo.setValidClickCount(reportRecord.getValidClickCount());
            gdtReportInfo.setValuableClickCost(reportRecord.getValuableClickCost());
            gdtReportInfo.setValuableClickCount(reportRecord.getValuableClickCount());
            gdtReportInfo.setValuableClickRate(reportRecord.getValuableClickRate());
            gdtReportInfo.setViewCount(reportRecord.getViewCount());
            gdtReportInfo.setViewUserCount(reportRecord.getViewUserCount());
            gdtReportInfo.setRetentionCount(reportRecord.getRetentionCount());
            gdtReportInfo.setRetentionCost(reportRecord.getRetentionCost());
            gdtReportInfo.setRetentionRate(reportRecord.getRetentionRate());
            GdtReportInfo gdtReportInfoUpdate = gdtReportInfoPersistService.queryByDateAndAccountId(gdtReportInfo.getCreateDate(), gdtReportInfo.getAccountId());
            if (ObjectUtils.isEmpty(gdtReportInfoUpdate)) {
                gdtReportInfoPersistService.insertSelective(gdtReportInfo);
            } else {
                gdtReportInfo.setId(gdtReportInfoUpdate.getId());
                gdtReportInfoPersistService.updateByPrimaryKeySelective(gdtReportInfo);
            }
            this.buildGdtMediaReport(gdtReportInfo);
        }
    }

    @Async
    public void buildGdtMediaReport(GdtReportInfo gdtReportInfo) {
        try {
            ReportMediaAccountDay reportMediaAccountDay = new ReportMediaAccountDay();
            reportMediaAccountDay.setChannelId(2);
            reportMediaAccountDay.setAccountId(gdtReportInfo.getAccountId().toString());
            reportMediaAccountDay.setTbDate(gdtReportInfo.getTbDate());
            reportMediaAccountDay.setImpression(gdtReportInfo.getViewCount().longValue());
            reportMediaAccountDay.setImpressionUser(gdtReportInfo.getViewUserCount().longValue());
            reportMediaAccountDay.setClick(gdtReportInfo.getValidClickCount().longValue());
            reportMediaAccountDay.setClickUser(gdtReportInfo.getClickUserCount().longValue());
            reportMediaAccountDay.setSpend(gdtReportInfo.getCost());
            reportMediaAccountDay.setConversion(gdtReportInfo.getConversionsCount().longValue());
            reportMediaAccountDay.setRetainCount(gdtReportInfo.getRetentionCount().longValue());
            // reportMediaAccountDay.setKeyCount();
            //  reportMediaAccountDay.setDownloadCount();
            //  reportMediaAccountDay.setInstallCount();
            //  reportMediaAccountDay.setActivateCount();
            ReportMediaAccountDay updateReportMedia = reportMediaPersistService.selectByTimeChannelAcc(gdtReportInfo.getTbDate(), 2, reportMediaAccountDay.getAccountId());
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

    private String walletUrl(String accessToken, Long accountId) {
        return nacosConfigConfiguration.getGdtWalletUrl() + "?access_token=" + accessToken + "&timestamp=" + System.currentTimeMillis() / 1000 + "&nonce=" +
                UUID.randomUUID().toString().replaceAll("-", "") + "&account_id=" + accountId;
    }


    private void dgOrganizationAccount(GdtOrganizationAccountRelationReq req, ThirdTokenConfig thirdTokenConfig) {
        req.setTimestamp(System.currentTimeMillis() / 1000);
        req.setNonce(UUID.randomUUID().toString().replace("-", ""));
        req.setPage(req.getPage() + 1);
        Map<String, Object> obj =
                JsonUtils.toObj(JsonUtils.toJsonSnake(req), new TypeReference<Map<String, Object>>() {
                });
        String str = httpInvoke.getStr(nacosConfigConfiguration.getGdtOrganizationAccountUrl(), null, obj);
        GdtOrganizationAccountRelationRes objSnake = JsonUtils.toObjSnake(str, GdtOrganizationAccountRelationRes.class);
        if (ObjectUtils.isEmpty(objSnake) || objSnake.getCode() != 0 || ObjectUtils.isEmpty(objSnake.getData())) {
            return;
        }
        GdtOrganizationAccountRelationRes.OrganizationAccountRelation data = objSnake.getData();
        if (CollectionUtils.isEmpty(data.getList())) {
            return;
        }
        List<GdtOrganizationAccountRelationRes.OrganizationAccountItem> list = data.getList();
        for (GdtOrganizationAccountRelationRes.OrganizationAccountItem item : list) {
            GdtAccountInfo gdtAccountInfo = new GdtAccountInfo();
            gdtAccountInfo.setParentId(thirdTokenConfig.getAccountId());
            gdtAccountInfo.setAccountId(item.getAccountId());
            gdtAccountInfo.setCorporationName(item.getCorporationName());
            gdtAccountInfo.setIsAdx(item.isAdx());
            gdtAccountInfo.setIsMp(item.isMp());
            GdtAccountInfo updateGdtAccount =
                    gdtAccountInfoPersistService.selectByAccountId(thirdTokenConfig.getAccountId(), item.getAccountId());
            if (ObjectUtils.isEmpty(updateGdtAccount)) {
                gdtAccountInfoPersistService.insertSelective(gdtAccountInfo);
            } else {
                gdtAccountInfo.setId(updateGdtAccount.getId());
                gdtAccountInfo.setUpdateTime(DateUtils.localDateNow());
                gdtAccountInfoPersistService.updateByPrimaryKeySelective(gdtAccountInfo);
            }
        }
        this.dgOrganizationAccount(req, thirdTokenConfig);

    }
}
