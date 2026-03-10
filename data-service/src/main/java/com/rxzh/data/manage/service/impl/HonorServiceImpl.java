package com.rxzh.data.manage.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.rxzh.data.api.honor.HonorService;
import com.rxzh.data.constant.DateConstant;
import com.rxzh.data.dto.base.BaseResponse;
import com.rxzh.data.dto.base.PageResult;
import com.rxzh.data.dto.honor.*;
import com.rxzh.data.manage.config.NacosConfigConfiguration;
import com.rxzh.data.manage.enums.CanlPipEnum;
import com.rxzh.data.manage.enums.DateEnum;
import com.rxzh.data.manage.http.HttpInvoke;
import com.rxzh.data.persist.dao.rx.data.model.HonorAccountInfo;
import com.rxzh.data.persist.dao.rx.data.model.HonorReport;
import com.rxzh.data.persist.dao.rx.data.model.ThirdTokenConfig;
import com.rxzh.data.persist.service.HonorAccountInfoPersistService;
import com.rxzh.data.persist.service.HonorReportPersistService;
import com.rxzh.data.persist.service.ThirdTokenConfigPersistService;
import com.rxzh.data.utils.BigDecimalUtil;
import com.rxzh.data.utils.DateUtils;
import com.rxzh.data.utils.JsonUtils;
import com.rxzh.data.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/13 17:53
 */
@Service
@Slf4j
public class HonorServiceImpl implements HonorService {

    @Autowired
    private HttpInvoke httpInvoke;

    @Autowired
    private ThirdTokenConfigPersistService thirdTokenConfigPersistService;

    @Autowired
    private NacosConfigConfiguration nacosConfigConfiguration;

    @Autowired
    private HonorAccountInfoPersistService honorAccountInfoPersistService;

    @Autowired
    private HonorReportPersistService honorReportPersistService;


    @Override
    public void queryToken() {
        log.info("获取荣耀的token");
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigPersistService.selectByExample(CanlPipEnum.HONOR.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            HonorTokenReq honorTokenReq = new HonorTokenReq();
            honorTokenReq.setGrantType("client_credentials");
            honorTokenReq.setClientId(thirdTokenConfig.getClientId());
            honorTokenReq.setClientSecret(thirdTokenConfig.getToken());
            String res = httpInvoke.postForm(nacosConfigConfiguration.getHonorTokenUrl(), JsonUtils.toJsonSnake(honorTokenReq), null);
            HonorTokenRes honorToken = JsonUtils.toObjSnake(res, HonorTokenRes.class);
            if (!ObjectUtils.isEmpty(honorToken)) {
                thirdTokenConfig.setAccessToken(honorToken.getAccessToken());
                thirdTokenConfig.setExpiresIn(honorToken.getExpiresIn().toString());
                thirdTokenConfig.setTokenType(honorToken.getTokenType());
                thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfig);
            }
        }
    }

    @Override
    public void queryCustomer() {
        log.info("查询荣耀下二代账户下子客");
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigPersistService.selectByExample(CanlPipEnum.HONOR.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            HonorCustomerReq honorCustomerReq = new HonorCustomerReq();
            honorCustomerReq.setPageIndex(0);
            honorCustomerReq.setPageSize(10);
            dgHonorCustomer(honorCustomerReq, thirdTokenConfig);
        }
    }

    @Override
    public void queryReport(String type) {
        log.info("获取荣耀报表数据");
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigPersistService.selectByExample(CanlPipEnum.HONOR.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            List<HonorAccountInfo> honorAccountInfos = honorAccountInfoPersistService.queryByParentId(thirdTokenConfig.getAccountId());
            if (CollectionUtils.isEmpty(honorAccountInfos)) {
                continue;
            }
            for (HonorAccountInfo honorAccountInfo : honorAccountInfos) {
                HonorCustomerReportReq honorCustomerReportReq = new HonorCustomerReportReq();
                honorCustomerReportReq.setPageIndex(0);
                honorCustomerReportReq.setPageSize(20);
                if (DateEnum.Y_DAY.name().equals(type)) {
                    honorCustomerReportReq.setStartTime(DateUtils.getPreviousDateStr(3, DateConstant.NORM_DATE_PATTERN)+" 00:00:00");
                    honorCustomerReportReq.setEndTime(DateUtils.getPreviousDateStr(1, DateConstant.NORM_DATE_PATTERN)+" 00:00:00");
                } else {
                    honorCustomerReportReq.setStartTime(DateUtils.now());
                    honorCustomerReportReq.setEndTime(DateUtils.now());
                }
                honorCustomerReportReq.setAccountIdOrName(honorAccountInfo.getAdvertiserId());
                this.dgHonorReport(honorCustomerReportReq, thirdTokenConfig);
            }
        }
    }

    private void dgHonorReport(HonorCustomerReportReq honorCustomerReportReq, ThirdTokenConfig thirdTokenConfig) {
        honorCustomerReportReq.setPageIndex(honorCustomerReportReq.getPageIndex() + 1);
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("x-request-id", UUID.randomUUID().toString().replace("-", ""));
        httpHeaders.add("Authorization", thirdTokenConfig.getTokenType() + " " + thirdTokenConfig.getAccessToken());
        String res = httpInvoke.postJson(nacosConfigConfiguration.getHonorCustomerReportUrl(), httpHeaders, JsonUtils.toJson(honorCustomerReportReq));
        HonorCustomerReportRes obj = JsonUtils.toObj(res, new TypeReference<HonorCustomerReportRes>() {
        });
        if (ObjectUtils.isEmpty(obj) || obj.getCode() !=0) {
            return;
        }
        if (CollectionUtils.isEmpty(obj.getData())) {
            return;
        }
        List<HonorCustomerReportRes.CustomerReportItem> data = obj.getData();
        for (HonorCustomerReportRes.CustomerReportItem item: data) {
            HonorReport honorReport = new HonorReport();
            honorReport.setAccountType(item.getAccountType());
            honorReport.setEnterpriseName(item.getEnterpriseName());
            honorReport.setAdvertiserId(item.getAdvertiserId());
            honorReport.setRemarkName(item.getRemarkName());
            honorReport.setAgencyEnterpriseName(item.getAgencyEnterpriseName());
            honorReport.setAgencyAdvertiserId(item.getAgencyAdvertiserId());
            honorReport.setAgencyAccountType(item.getAgencyAccountType());
            honorReport.setStaticTime(item.getStaticTime());
            honorReport.setImpressionCount(item.getImpressionCount());
            honorReport.setClickCount(item.getClickCount());
            honorReport.setCardPromotionCount(item.getCardPromotionCount());
            honorReport.setCardPromotionDownCount(item.getCardPromotionDownCount());
            honorReport.setTuneCount(item.getTuneCount());
            honorReport.setAdBilling(BigDecimalUtil.divide(item.getAdBilling(),new BigDecimal(1000000)));
            honorReport.setCashCount(BigDecimalUtil.divide(item.getCashCount(),new BigDecimal(1000000)));
            honorReport.setVirtualCount(BigDecimalUtil.divide(item.getVirtualCount(),new BigDecimal(1000000)));
            honorReport.setFinishDownload(item.getFinishDownload());
            HonorReport honorReportUp = honorReportPersistService.queryByTimeAndId(item.getStaticTime(), item.getAdvertiserId());
            if (ObjectUtils.isEmpty(honorReportUp)) {
                honorReportPersistService.insertSelective(honorReport);
            } else {
                honorReport.setId(honorReportUp.getId());
                honorReport.setUpdateTime(LocalDateTime.now());
                honorReportPersistService.updateByPrimaryKeySelective(honorReport);
            }
        }
        dgHonorReport(honorCustomerReportReq,thirdTokenConfig);
    }


    private void dgHonorCustomer(HonorCustomerReq honorCustomerReq, ThirdTokenConfig thirdTokenConfig) {
        honorCustomerReq.setPageIndex(honorCustomerReq.getPageIndex() + 1);
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("x-request-id", UUID.randomUUID().toString().replace("-", ""));
        httpHeaders.add("Authorization", thirdTokenConfig.getTokenType() + " " + thirdTokenConfig.getAccessToken());
        String res = httpInvoke.postJson(nacosConfigConfiguration.getHonorCustomerUrl(), httpHeaders, JsonUtils.toJson(honorCustomerReq));
        BaseResponse<PageResult<HonorCustomerRes>> obj = JsonUtils.toObj(res, new TypeReference<BaseResponse<PageResult<HonorCustomerRes>>>() {
        });

        if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0 || ObjectUtils.isEmpty(obj.getData())) {
            return;
        }
        if (CollectionUtils.isEmpty(obj.getData().getData())) {
            return;
        }
        List<HonorCustomerRes> customers = obj.getData().getData();
        for (HonorCustomerRes customerRes : customers) {
            if (StringUtils.isBlank(customerRes.getAdvertiserId())) {
                continue;
            }
            HonorAccountInfo honorAccountInfo = new HonorAccountInfo();
            honorAccountInfo.setParentId(thirdTokenConfig.getAccountId());
            honorAccountInfo.setEnterpriseName(customerRes.getEnterpriseName());
            honorAccountInfo.setAdvertiserId(customerRes.getAdvertiserId());
            honorAccountInfo.setUserId(customerRes.getUserId());
            honorAccountInfo.setAccountType(customerRes.getAccountType());
            honorAccountInfo.setBindStatus(customerRes.getBindStatus());
            honorAccountInfo.setAccountStatus(customerRes.getAccountStatus());
            honorAccountInfo.setCreateDateTime(customerRes.getCreateDateTime());
            honorAccountInfo.setAccountCostToday(BigDecimalUtil.divide(customerRes.getAccountCostToday(), new BigDecimal(1000000)));
            honorAccountInfo.setCashBalance(BigDecimalUtil.divide(customerRes.getCashBalance(), new BigDecimal(1000000)));
            honorAccountInfo.setInventedBalance(BigDecimalUtil.divide(customerRes.getInventedBalance(), new BigDecimal(1000000)));
            honorAccountInfo.setRebateBalance(BigDecimalUtil.divide(customerRes.getRebateBalance(), new BigDecimal(1000000)));
            honorAccountInfo.setAuthorizeBegin(customerRes.getAuthorizeBegin());
            honorAccountInfo.setAuthorizeEnd(customerRes.getAuthorizeEnd());
            honorAccountInfo.setAlias(customerRes.getAlias());
            honorAccountInfo.setCustomerId(customerRes.getCustomerId());
            honorAccountInfo.setCreditBalance(BigDecimalUtil.divide(customerRes.getCreditBalance(), new BigDecimal(1000000)));
            honorAccountInfo.setOperationName(customerRes.getOperationName());
            honorAccountInfo.setAgencyAdvertiserId(customerRes.getAgencyAdvertiserId());
            honorAccountInfo.setAgencyEnterpriseName(customerRes.getAgencyEnterpriseName());
            honorAccountInfo.setAgencyAccountType(customerRes.getAgencyAccountType());
            honorAccountInfo.setIndustryName(customerRes.getIndustryName());
            HonorAccountInfo honorAccountInfoUpdate = honorAccountInfoPersistService.queryByAdvertiserId(customerRes.getAdvertiserId());
            if (!ObjectUtils.isEmpty(honorAccountInfoUpdate)) {
                honorAccountInfo.setId(honorAccountInfoUpdate.getId());
                honorAccountInfo.setUpdateTime(LocalDateTime.now());
                honorAccountInfoPersistService.updateByPrimaryKeySelective(honorAccountInfo);
            } else {
                honorAccountInfoPersistService.insertSelective(honorAccountInfo);
            }
        }
        dgHonorCustomer(honorCustomerReq, thirdTokenConfig);
    }


}
