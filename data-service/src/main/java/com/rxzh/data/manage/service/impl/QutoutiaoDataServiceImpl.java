package com.rxzh.data.manage.service.impl;

import com.rxzh.data.api.qutoutiao.QutoutiaoDataService;
import com.rxzh.data.constant.ColumnConstant;
import com.rxzh.data.constant.DateConstant;
import com.rxzh.data.dto.base.BaseResponse;
import com.rxzh.data.dto.qutoutiao.*;
import com.rxzh.data.manage.cache.RxRedisConfiguration;
import com.rxzh.data.manage.config.NacosConfigConfiguration;
import com.rxzh.data.manage.enums.CanlPipEnum;
import com.rxzh.data.manage.enums.DateEnum;
import com.rxzh.data.manage.enums.RespStatusEnum;
import com.rxzh.data.manage.exception.RxDataException;
import com.rxzh.data.manage.http.HttpInvoke;
import com.rxzh.data.persist.dao.rx.data.model.QttAccountInfo;
import com.rxzh.data.persist.dao.rx.data.model.QttReportInfo;
import com.rxzh.data.persist.dao.rx.data.model.ReportMediaAccountDay;
import com.rxzh.data.persist.dao.rx.data.model.ThirdTokenConfig;
import com.rxzh.data.persist.service.QttAccountInfoPersistService;
import com.rxzh.data.persist.service.QttReportInfoPersistService;
import com.rxzh.data.persist.service.ReportMediaPersistService;
import com.rxzh.data.persist.service.ThirdTokenConfigPersistService;
import com.rxzh.data.utils.BigDecimalUtil;
import com.rxzh.data.utils.DateUtils;
import com.rxzh.data.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/11 14:26
 */
@Service
@DubboService
@Slf4j
public class QutoutiaoDataServiceImpl implements QutoutiaoDataService {

    @Autowired
    private ReportMediaPersistService reportMediaPersistService;

    @Autowired
    private HttpInvoke httpInvoke;

    @Autowired
    private QttReportInfoPersistService qttReportInfoPersistService;

    @Autowired
    private ThirdTokenConfigPersistService thirdTokenConfigPersistService;

    private RedisTemplate<String, Object> rxRedisTemplate;

    @Autowired
    private NacosConfigConfiguration nacosConfigConfiguration;

    @Autowired
    private QttAccountInfoPersistService qttAccountInfoPersistService;

    @Autowired
    @Qualifier(value = RxRedisConfiguration.REDIS_TEMPLATE_NAME)
    public void setRxRedisTemplate(RedisTemplate<String, Object> rxRedisTemplate) {
        this.rxRedisTemplate = rxRedisTemplate;
    }

    public static final String QUERY = "{\"fields\":[\"account_id\",\"username\",\"display_name\",\"balance\",\"coupon\",\"compensation\"]}";

    @Override
    public void queryReport(String type) {
        log.info("查询报表数据");
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigPersistService.selectByExample(CanlPipEnum.QTT.name());
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return;
        }
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            List<QttAccountInfo> qttAccountInfos = qttAccountInfoPersistService.queryByClientId(thirdTokenConfig.getClientId());
            for (QttAccountInfo qttAccountInfo : qttAccountInfos) {
                QueryReport queryReport = new QueryReport();
                if (DateEnum.Y_DAY.name().equals(type)) {
                    queryReport.setStartDate(DateUtils.getPreviousDateStr(3, DateConstant.NORM_DATE_PATTERN));
                    queryReport.setEndDate(DateUtils.getPreviousDateStr(1, DateConstant.NORM_DATE_PATTERN));
                } else {
                    queryReport.setStartDate(DateUtils.nowStrDate());
                    queryReport.setEndDate(DateUtils.nowStrDate());
                }
                queryReport.setLevel("account");
                queryReport.setGroupBy(Arrays.asList("STAT_GROUP_BY_FIELD_STAT_TIME").toArray(new String[0]));
                queryReport.setPage(0);
                queryReport.setPageSize(100);
                queryReport.setTimeGranularity("date");
                List<String> list = Arrays.asList("impression", "click", "cash_cost", "coupon_cost", "download", "api_app_active", "api_app_register", "api_lp_sform", "api_app_lahuo");
                queryReport.setFields(list);
                queryReport.setOrderField("date");
                queryReport.setOrderType("asc");
                this.dgQtReport(qttAccountInfo.getAccountId(), thirdTokenConfig.getAccessToken(),queryReport);
            }
        }
    }

    private void dgQtReport(Long accountId, String token,QueryReport queryReport) {
        queryReport.setPage(queryReport.getPage()+1);
        HttpHeaders headers = new HttpHeaders();
        headers.add("OGW_ACCESS_TOKEN", token);
        String str = httpInvoke.getStr(this.buildReportUrl(accountId, JsonUtils.toJsonSnake(queryReport)), headers, null);
        QttReportRes objSnake = JsonUtils.toObjSnake(str, QttReportRes.class);
        if (ObjectUtils.isEmpty(objSnake) || ObjectUtils.isEmpty(objSnake.getData()) || ObjectUtils.isEmpty(objSnake.getData().getList())) {
            return;
        }
        List<QttReportRes.RecordItem> list = objSnake.getData().getList();
        for (QttReportRes.RecordItem recordItem : list) {
            QttReportInfo qttReportInfo = new QttReportInfo();
            BeanUtils.copyProperties(recordItem,qttReportInfo);
            qttReportInfo.setAccountId(accountId);
            qttReportInfo.setClick(recordItem.getClick());
            qttReportInfo.setImpression(recordItem.getImpression());
            qttReportInfo.setLevelType(qttReportInfo.getLevelType());
            qttReportInfo.setGroupType(qttReportInfo.getGroupType());
            qttReportInfo.setCreateDate(DateUtils.formatDate(recordItem.getDate(), DateConstant.NORM_DATE_PATTERN));
            qttReportInfo.setTbDate(DateUtils.strTranLocalData(recordItem.getDate()+" 00:00:00",DateConstant.NORM_DATETIME_PATTERN));
            qttReportInfo.setCashCost(BigDecimalUtil.divide(recordItem.getCashCost(),new BigDecimal(100)));
            qttReportInfo.setCouponCost(BigDecimalUtil.divide(recordItem.getCouponCost(),new BigDecimal(100)));
            QttReportInfo qttReportInfoUpdate = qttReportInfoPersistService.queryByAccountId(DateUtils.formatDate(recordItem.getDate(), DateConstant.NORM_DATE_PATTERN), accountId);
            if (ObjectUtils.isEmpty(qttReportInfoUpdate)) {
                qttReportInfoPersistService.insertSelective(qttReportInfo);
            } else {
                qttReportInfo.setId(qttReportInfoUpdate.getId());
                qttReportInfoPersistService.updateByPrimaryKeySelective(qttReportInfo);
            }
            this.buildQTTMediaReport(qttReportInfo);
        }
    }

    public void buildQTTMediaReport(QttReportInfo qttReportInfo) {
        try {
            ReportMediaAccountDay reportMediaAccountDay = new ReportMediaAccountDay();
            reportMediaAccountDay.setChannelId(CanlPipEnum.QTT.getKey());
            reportMediaAccountDay.setAccountId(qttReportInfo.getAccountId().toString());
            reportMediaAccountDay.setTbDate(qttReportInfo.getTbDate());
            reportMediaAccountDay.setImpression(qttReportInfo.getImpression().longValue());
            reportMediaAccountDay.setClick(qttReportInfo.getClick().longValue());
            reportMediaAccountDay.setSpend(qttReportInfo.getCashCost());
            reportMediaAccountDay.setCouponSpend(qttReportInfo.getCouponCost());
            reportMediaAccountDay.setActivateCount(qttReportInfo.getApiAppActive().longValue());
            reportMediaAccountDay.setRegisterCount(qttReportInfo.getApiAppRegister().longValue());
            reportMediaAccountDay.setRetainCount(qttReportInfo.getNextDayOpen().longValue());
            reportMediaAccountDay.setLahuoCount(qttReportInfo.getApiAppLahuo().longValue());
            ReportMediaAccountDay updateReportMedia = reportMediaPersistService.selectByTimeChannelAcc(qttReportInfo.getTbDate(), reportMediaAccountDay.getChannelId(), reportMediaAccountDay.getAccountId());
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

    private String buildReportUrl(Long accountId, String query) {
        return nacosConfigConfiguration.getQttAccountReportUrl() + "?account_id=" + accountId + "&query=" + query;
    }

    @Override
    public void queryAccountInfo() {
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigPersistService.selectByExample(CanlPipEnum.QTT.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            AdvertiserReq advertiserReq = new AdvertiserReq();
            advertiserReq.setClientId(thirdTokenConfig.getClientId());
            advertiserReq.setTokenType("refresh_token");
            advertiserReq.setToken(thirdTokenConfig.getRefreshToken());
            Map<String, Object> obj = JsonUtils.toObj(JsonUtils.toJsonSnake(advertiserReq), Map.class);
            String invoke = httpInvoke.getStr(nacosConfigConfiguration.getAdvertiserUrl(), null, obj);
            BaseResponse response = JsonUtils.toObj(invoke, BaseResponse.class);
            if (!ObjectUtils.isEmpty(response) && response.getCode() == 200) {
                AdvertiserRes res = JsonUtils.toObjSnake(JsonUtils.toJson(response.getData()), AdvertiserRes.class);
                if (ObjectUtils.isEmpty(res)) {
                    log.info("获取qtt账户信息出错");
                    return;
                }
                List<AdvertiserRes.AuthInfo> authInfo = res.getAuthInfo();
                if (!CollectionUtils.isEmpty(authInfo)) {
                    for (AdvertiserRes.AuthInfo acc : authInfo) {
                        QttAccountInfo qttAccountInfo = new QttAccountInfo();
                        qttAccountInfo.setClientId(thirdTokenConfig.getClientId());
                        qttAccountInfo.setAccountId(acc.getAccountId());
                        qttAccountInfo.setName(acc.getName());
                        qttAccountInfo.setRole(acc.getRole());
                        QttAccountInfo updateQttAccount = qttAccountInfoPersistService.selectByAccountId(acc.getAccountId());
                        if (ObjectUtils.isEmpty(updateQttAccount)) {
                            qttAccountInfoPersistService.insertSelective(qttAccountInfo);
                        } else {
                            updateQttAccount.setName(acc.getName());
                            updateQttAccount.setRole(acc.getRole());
                            qttAccountInfoPersistService.updateByPrimaryKeySelective(updateQttAccount);
                        }
                    }
                }
            }


        }


    }

    @Override
    public void queryToken() {
        QttTokenReq req = new QttTokenReq();
        req.setClientId(nacosConfigConfiguration.getQttClientId());
        req.setRefreshToken(nacosConfigConfiguration.getQttRefreshToken());
        log.info("获取token请求->{}", JsonUtils.toJson(req));
        String str = httpInvoke.postForm(nacosConfigConfiguration.getQttTokenUrl(), JsonUtils.toJsonSnake(req), null);
        BaseResponse obj = JsonUtils.toObj(str, BaseResponse.class);
        if (!ObjectUtils.isEmpty(obj) && obj.getCode() == 200) {
            QttTokenRes data = JsonUtils.toObjSnake(JsonUtils.toJson(obj.getData()), QttTokenRes.class);
            if (ObjectUtils.isEmpty(data)) {
                log.info("获取qtt刷新token失败");
                return;
            }
            ThirdTokenConfig thirdTokenConfig = thirdTokenConfigPersistService.selectByClientId(CanlPipEnum.QTT.name(), nacosConfigConfiguration.getQttClientId());
            thirdTokenConfig.setAccessToken(data.getAccessToken());
            thirdTokenConfig.setRefreshToken(data.getRefreshToken());
            thirdTokenConfig.setExpiresIn(data.getExpiresIn().toString());
            thirdTokenConfig.setTokenType(data.getTokenType());
            thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfig);
            rxRedisTemplate.opsForValue().set(ColumnConstant.QT_TOKEN, data.getAccessToken());
        }
    }

    @Override
    public void queryAccount() {
        List<ThirdTokenConfig> thirdTokenConfigs =
                thirdTokenConfigPersistService.selectByExample(CanlPipEnum.QTT.name());
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return;
        }

        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            List<QttAccountInfo> qttAccountInfos = qttAccountInfoPersistService.queryByClientId(thirdTokenConfig.getClientId());
            if (CollectionUtils.isEmpty(qttAccountInfos)) {
                continue;
            }
            for (QttAccountInfo qttAccountInfo : qttAccountInfos) {
                String url = nacosConfigConfiguration.getAccountInfoUrl() + "?account_id=" + qttAccountInfo.getAccountId()
                        + "&query=" + QUERY;
                HttpHeaders httpHeaders = new HttpHeaders();
                httpHeaders.add("OGW_ACCESS_TOKEN", thirdTokenConfig.getAccessToken());
                String str = httpInvoke.getStr(url, httpHeaders, null);
                AccountRes objSnake = JsonUtils.toObjSnake(str, AccountRes.class);
                if (ObjectUtils.isEmpty(objSnake) || objSnake.getCode() != 200 || ObjectUtils.isEmpty(objSnake.getData())) {
                    continue;
                }
                AccountRes.AccountData data = objSnake.getData();
                qttAccountInfo.setDisplayName(data.getDisplayName());
                qttAccountInfo.setBalance(data.getBalance());
                qttAccountInfo.setCompensation(data.getCompensation());
                qttAccountInfo.setCoupon(data.getCoupon());
                qttAccountInfoPersistService.updateByPrimaryKeySelective(qttAccountInfo);
            }
        }

    }

    @Override
    public QttCosRes queryCos() {
        log.info("获取OSS临时权限");
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("OGW_ACCESS_TOKEN",null);
        String res = httpInvoke.getStr(nacosConfigConfiguration.getQttCosUrl(), httpHeaders, null);
        QttCosRes objSnake = JsonUtils.toObjSnake(res, QttCosRes.class);
        if (ObjectUtils.isEmpty(objSnake) || objSnake.getCode() !=200) {
            throw new RxDataException(RespStatusEnum.FAILURE.getValue(),"获取OSS失败");
        }
        return objSnake;
    }

    @Override
    public AudienceRes querySts() {

        return null;
    }
}
