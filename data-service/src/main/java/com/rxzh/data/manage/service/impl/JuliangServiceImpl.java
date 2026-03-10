package com.rxzh.data.manage.service.impl;

import com.rxzh.data.api.juliang.JuliangService;
import com.rxzh.data.constant.DateConstant;
import com.rxzh.data.dto.base.BaseResponse;
import com.rxzh.data.dto.juliang.*;
import com.rxzh.data.manage.config.NacosConfigConfiguration;
import com.rxzh.data.manage.enums.CanlPipEnum;
import com.rxzh.data.manage.enums.DateEnum;
import com.rxzh.data.manage.http.HttpInvoke;
import com.rxzh.data.persist.dao.rx.data.model.*;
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

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/11 15:28
 */
@Service
@Slf4j
public class JuliangServiceImpl implements JuliangService {

    @Autowired
    private ReportMediaPersistService reportMediaPersistService;

    @Autowired
    private JlGgzRecordPersistService jlGgzRecordPersistService;

    @Autowired
    private JlAccountInfoPersistService jlAccountInfoPersistService;

    @Autowired
    private JlAgentInfoPersistService jlAgentInfoPersistService;

    @Autowired
    private JlConfigPersistService jlConfigPersistService;

    @Autowired
    private ThirdTokenConfigPersistService thirdTokenConfigPersistService;

    @Autowired
    private HttpInvoke httpInvoke;

    @Autowired
    private NacosConfigConfiguration nacosConfigConfiguration;

    public static final String FILED =
        "[\"cost\",\"show\",\"avg_show_cost\",\"click\",\"avg_click_cost\",\"ctr\",\"convert\",\"convert_cost\",\"convert_rate\",\"deep_convert\",\"deep_convert_cost\",\"deep_convert_rate\",\"attribution_convert\",\"attribution_convert_cost\",\"attribution_deep_convert\",\"attribution_deep_convert_cost\",\"download_start\",\"download_start_cost\",\"download_start_rate\",\"download_finish\",\"download_finish_cost\",\"download_finish_rate\",\"click_install\",\"install_finish\",\"install_finish_cost\",\"install_finish_rate\",\"active\",\"active_cost\",\"active_rate\",\"register\",\"active_register_cost\",\"active_register_rate\",\"next_day_open\",\"next_day_open_cost\",\"next_day_open_rate\",\"attribution_next_day_open_cnt\",\"attribution_next_day_open_cost\",\"attribution_next_day_open_rate\",\"attribution_retention_2d_cnt\",\"attribution_retention_2d_cost\",\"attribution_retention_2d_rate\",\"attribution_retention_3d_cnt\",\"attribution_retention_3d_cost\",\"attribution_retention_3d_rate\",\"attribution_retention_4d_cnt\",\"attribution_retention_4d_cost\",\"attribution_retention_4d_rate\",\"attribution_retention_5d_cnt\",\"attribution_retention_5d_cost\",\"attribution_retention_5d_rate\",\"attribution_retention_6d_cnt\",\"attribution_retention_6d_cost\",\"attribution_retention_6d_rate\",\"attribution_retention_7d_cnt\",\"attribution_retention_7d_cost\",\"attribution_retention_7d_rate\",\"attribution_retention_7d_sum_cnt\",\"attribution_retention_7d_total_cost\",\"game_addiction\",\"game_addiction_cost\",\"game_addiction_rate\",\"pay_count\",\"active_pay_cost\",\"active_pay_rate\",\"loan_completion\",\"loan_completion_cost\",\"loan_completion_rate\",\"pre_loan_credit\",\"pre_loan_credit_cost\",\"loan_credit\",\"loan_credit_cost\",\"loan_credit_rate\",\"in_app_uv\",\"in_app_detail_uv\",\"in_app_cart\",\"in_app_pay\",\"in_app_order\",\"attribution_game_pay_7d_count\",\"attribution_game_pay_7d_cost\",\"attribution_active_pay_7d_per_count\",\"game_pay_cost\",\"game_pay_count\",\"phone\",\"form\",\"map_search\",\"button\",\"view\",\"download\",\"qq\",\"lottery\",\"vote\",\"message\",\"redirect\",\"shopping\",\"consult\",\"wechat\",\"phone_confirm\",\"phone_connect\",\"consult_effective\",\"coupon\",\"coupon_single_page\",\"redirect_to_shop\",\"poi_collect\",\"poi_address_click\",\"luban_order_cnt\",\"luban_order_stat_amount\",\"luban_order_roi\",\"luban_live_enter_cnt\",\"live_watch_one_minute_count\",\"luban_live_follow_cnt\",\"live_fans_club_join_cnt\",\"luban_live_comment_cnt\",\"luban_live_share_cnt\",\"luban_live_gift_cnt\",\"luban_live_gift_amount\",\"luban_live_slidecart_click_cnt\",\"luban_live_click_product_cnt\",\"luban_live_pay_order_count\",\"luban_live_pay_order_stat_cost\",\"live_component_click_count\",\"live_component_click_cost\",\"live_component_click_rate\",\"wechat_login_count\",\"attribution_wechat_login_30d_count\",\"wechat_login_cost\",\"attribution_wechat_login_30d_cost\",\"wechat_first_pay_count\",\"attribution_wechat_first_pay_30d_count\",\"wechat_first_pay_cost\",\"attribution_wechat_first_pay_30d_cost\",\"wechat_first_pay_rate\",\"attribution_wechat_first_pay_30d_rate\",\"wechat_pay_amount\",\"attribution_wechat_pay_30d_amount\",\"attribution_wechat_pay_30d_roi\",\"phone_effective\",\"total_play\",\"valid_play\",\"valid_play_cost\",\"valid_play_rate\",\"play_25_feed_break\",\"play_50_feed_break\",\"play_75_feed_break\",\"play_100_feed_break\",\"average_play_time_per_play\",\"play_over_rate\",\"wifi_play_rate\",\"wifi_play\",\"play_duration_sum\",\"advanced_creative_phone_click\",\"advanced_creative_counsel_click\",\"advanced_creative_form_click\",\"advanced_creative_coupon_addition\",\"advanced_creative_form_submit\",\"card_show\",\"share\",\"comment\",\"like\",\"follow\",\"home_visited\",\"ies_challenge_click\",\"ies_music_click\",\"location_click\",\"message_action\",\"click_landing_page\",\"click_shopwindow\",\"click_website\",\"click_download\",\"click_call_dy\",\"submit_certification_count\",\"approval_count\",\"first_rental_order_count\",\"first_order_count\",\"commute_first_pay_count\",\"attribution_active_pay_intra_one_day_count\",\"attribution_active_pay_intra_one_day_cost\",\"attribution_active_pay_intra_one_day_rate\",\"attribution_active_pay_intra_one_day_amount\",\"attribution_active_pay_intra_one_day_roi\",\"attribution_micro_game_0d_ltv\",\"attribution_micro_game_3d_ltv\",\"attribution_micro_game_7d_ltv\",\"attribution_micro_game_0d_roi\",\"attribution_micro_game_3d_roi\",\"attribution_micro_game_7d_roi\",\"attribution_game_in_app_ltv_1day\",\"attribution_game_in_app_ltv_7days\",\"attribution_game_in_app_roi_1day\",\"attribution_game_in_app_roi_3days\",\"attribution_game_in_app_roi_5days\",\"attribution_game_in_app_roi_7days\",\"attribution_active_pay_7d_count\",\"attribution_active_pay_7d_rate\",\"attribution_game_in_app_ltv_2days\",\"attribution_game_in_app_ltv_4days\",\"attribution_game_in_app_ltv_6days\",\"attribution_game_in_app_ltv_8days\",\"attribution_game_in_app_roi_2days\",\"attribution_game_in_app_roi_4days\",\"attribution_game_in_app_roi_6days\",\"attribution_game_in_app_roi_8days\",\"attribution_active_pay_7d_cost\",\"attribution_day_active_pay_count\",\"stat_pay_amount\",\"pay_amount_roi\",\"customer_effective\",\"stat_union_ltv_0\",\"stat_union_ltv_3\",\"stat_union_ltv_7\",\"union_roi_0\",\"union_roi_3\",\"union_roi_7\"]";

    @Override
    public void callBackAuthCode(String uid, String appId, String materialAuthStatus, String state, String authCode) {
        log.info("获取巨量auth2code数据->uid[{}] appId->[{}] materialAuthStatus->[{}] state->[{}] authCode->[{}]", uid, appId,
            materialAuthStatus, state, authCode);
        List<ThirdTokenConfig> thirdTokenConfigs =
            thirdTokenConfigPersistService.selectByExample(CanlPipEnum.JL.name());
        ThirdTokenConfig thirdTokenConfig = new ThirdTokenConfig();
        thirdTokenConfig.setCanlPip(CanlPipEnum.JL.name());
        thirdTokenConfig.setAccountId(uid);
        thirdTokenConfig.setClientId(appId);
        thirdTokenConfig.setAccountRole(materialAuthStatus);
        thirdTokenConfig.setToken(authCode);
        thirdTokenConfig.setTokenType(state);
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            thirdTokenConfigPersistService.insertSelective(thirdTokenConfig);
        } else {
            for (ThirdTokenConfig thirdToken : thirdTokenConfigs) {
                if (thirdToken.getAccountId().equals(uid)) {
                    thirdToken.setAccountRole(materialAuthStatus);
                    thirdToken.setToken(authCode);
                    thirdToken.setTokenType(state);
                    thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdToken);
                }

            }
            List<String> uids =
                thirdTokenConfigs.stream().map(ThirdTokenConfig::getAccountId).collect(Collectors.toList());
            if (!uids.contains(uid)) {
                thirdTokenConfigPersistService.insertSelective(thirdTokenConfig);
            }
        }
        // todo 补全token
        try {
            this.queryToken();
        } catch (Exception e) {
            log.info("获取token失败", e);
        }

    }

    @Override
    public void queryToken() {
        log.info("巨量查询token");
        List<ThirdTokenConfig> thirdTokenConfigs =
            thirdTokenConfigPersistService.selectByExample(CanlPipEnum.JL.name());
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return;
        }
        JlAccessTokenReq jlAccessTokenReq = new JlAccessTokenReq();
        jlAccessTokenReq.setAppId(Long.valueOf(nacosConfigConfiguration.getJlAppId()));
        jlAccessTokenReq.setSecret(nacosConfigConfiguration.getJlAppSecret());
        jlAccessTokenReq.setGrantType("auth_code");
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            jlAccessTokenReq.setAuthCode(thirdTokenConfig.getToken());
            String str = httpInvoke.postJson(nacosConfigConfiguration.getJlTokenUrl(), null,
                JsonUtils.toJsonSnake(jlAccessTokenReq));
            JlAccessTokenRes obj = JsonUtils.toObjSnake(str, JlAccessTokenRes.class);
            if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
                continue;
            }
            JlAccessTokenRes.JlAccessToken data = obj.getData();
            if (ObjectUtils.isEmpty(data)) {
                continue;
            }
            thirdTokenConfig.setAccessToken(data.getAccessToken());
            thirdTokenConfig.setRefreshToken(data.getRefreshToken());
            thirdTokenConfig.setExpiresIn(data.getExpiresIn().toString());
            thirdTokenConfig.setRefreshExpiresIn(data.getRefreshTokenExpiresIn().toString());
            thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfig);
        }

    }

    @Override
    public void queryRefreshToken() {
        log.info("获取巨量刷新token");
        List<ThirdTokenConfig> thirdTokenConfigs =
            thirdTokenConfigPersistService.selectByExample(CanlPipEnum.JL.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            JlAccessRefreshReq jlAccessRefreshReq = new JlAccessRefreshReq();
            jlAccessRefreshReq.setAppId(Long.valueOf(nacosConfigConfiguration.getJlAppId()));
            jlAccessRefreshReq.setSecret(nacosConfigConfiguration.getJlAppSecret());
            jlAccessRefreshReq.setGrantType("refresh_token");
            jlAccessRefreshReq.setRefreshToken(thirdTokenConfig.getRefreshToken());
            String str = httpInvoke.postJson(nacosConfigConfiguration.getJlRefreshUrl(), null,
                JsonUtils.toJsonSnake(jlAccessRefreshReq));
            JlAccessRefreshRes objSnake = JsonUtils.toObjSnake(str, JlAccessRefreshRes.class);
            if (ObjectUtils.isEmpty(objSnake) || objSnake.getCode() != 0) {
                continue;
            }
            JlAccessRefreshRes.JlAccessRefresh data = objSnake.getData();
            if (ObjectUtils.isEmpty(data)) {
                continue;
            }
            thirdTokenConfig.setAccessToken(data.getAccessToken());
            thirdTokenConfig.setExpiresIn(data.getExpiresIn().toString());
            thirdTokenConfig.setRefreshToken(data.getRefreshToken());
            thirdTokenConfig.setRefreshExpiresIn(data.getRefreshTokenExpiresIn().toString());
            thirdTokenConfig.setUpdateTime(DateUtils.localDateNow());
            thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfig);
        }
    }


    @Override
    public void queryAccountInfo() {
        log.info("获取巨量账户信息");
        List<ThirdTokenConfig> thirdTokenConfigs =
            thirdTokenConfigPersistService.selectByExample(CanlPipEnum.JL.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            String url =
                nacosConfigConfiguration.getJlAdvertiserUrl() + "?access_token=" + thirdTokenConfig.getAccessToken();
            String str = httpInvoke.getStr(url, null, null);
            BaseResponse obj = JsonUtils.toObj(str, BaseResponse.class);
            if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
                continue;
            }
            JlAdvertiserRes res = JsonUtils.toObjSnake(JsonUtils.toJson(obj.getData()), JlAdvertiserRes.class);
            if (ObjectUtils.isEmpty(res) || CollectionUtils.isEmpty(res.getList())) {
                continue;
            }
            List<JlAdvertiserRes.JlAdvertiserIterm> list = res.getList();
            for (JlAdvertiserRes.JlAdvertiserIterm jlAdvertiserIterm : list) {
                JlConfig jlConfig = new JlConfig();
                jlConfig.setParentId(thirdTokenConfig.getAccountId());
                jlConfig.setAdvertiserId(jlAdvertiserIterm.getAdvertiserId());
                jlConfig.setAdvertiserName(jlAdvertiserIterm.getAdvertiserName());
                jlConfig.setAdvertiserRole(jlAdvertiserIterm.getAdvertiserRole());
                jlConfig.setIsValid(jlAdvertiserIterm.isValid());
                jlConfig.setAccountRole(jlAdvertiserIterm.getAccountRole());
                JlConfig jlCon = jlConfigPersistService.queryAdvertiserId(thirdTokenConfig.getAccountId(),
                    jlAdvertiserIterm.getAdvertiserId());
                if (ObjectUtils.isEmpty(jlCon)) {
                    jlConfigPersistService.insertSelective(jlConfig);
                } else {
                    jlCon.setIsValid(jlAdvertiserIterm.isValid());
                    jlCon.setAdvertiserRole(jlAdvertiserIterm.getAdvertiserRole());
                    jlCon.setAdvertiserName(jlAdvertiserIterm.getAdvertiserName());
                    jlConfigPersistService.updateByPrimaryKeySelective(jlCon);
                }
                // Todo 查询账户信息
                HttpHeaders httpHeaders = new HttpHeaders();
                httpHeaders.add("Access-Token", thirdTokenConfig.getAccessToken());
                JlAccountInfoReq jlAccountInfoReq = new JlAccountInfoReq();
                jlAccountInfoReq.setCcAccountId(jlAdvertiserIterm.getAdvertiserId());
                jlAccountInfoReq.setPage(0);
                jlAccountInfoReq.setPageSize(100);
                this.dgBuildCustomer(jlAccountInfoReq, httpHeaders, thirdTokenConfig.getAccountId());
            }

        }

    }

    @Override
    public void queryAgentInfo() {
        log.info("获取代理账户信息");
        List<ThirdTokenConfig> thirdTokenConfigs =
            thirdTokenConfigPersistService.selectByExample(CanlPipEnum.JL.name());
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return;
        }
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            List<JlAccountInfo> jlAccountInfos =
                jlAccountInfoPersistService.queryByParentId(thirdTokenConfig.getAccountId());
            if (CollectionUtils.isEmpty(jlAccountInfos)) {
                continue;
            }
            List<Long> advertiserIds =
                jlAccountInfos.stream().map(JlAccountInfo::getAdvertiserId).collect(Collectors.toList());
            String url = nacosConfigConfiguration.getJlCustomerAgentUrl() + "?account_ids=" + advertiserIds;
            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.add("Access-Token", thirdTokenConfig.getAccessToken());
            String str = httpInvoke.getStr(url, httpHeaders, null);
            JlQueryAgentInfoRes obj = JsonUtils.toObjSnake(str, JlQueryAgentInfoRes.class);
            if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0 || ObjectUtils.isEmpty(obj.getData())) {
                continue;
            }
            List<JlQueryAgentInfoRes.JlQueryAgentItem> accountDetailList = obj.getData().getAccountDetailList();
            if (CollectionUtils.isEmpty(accountDetailList)) {
                continue;
            }
            for (JlQueryAgentInfoRes.JlQueryAgentItem item : accountDetailList) {
                JlAgentInfoWithBLOBs jlAgentInfo = new JlAgentInfoWithBLOBs();
                jlAgentInfo.setAdvCompanyId(item.getAdvCompanyId());
                jlAgentInfo.setAdvCompanyName(item.getAdvCompanyName());
                jlAgentInfo.setAdvertiserId(item.getAdvertiserId());
                jlAgentInfo.setAdvertiserName(item.getAdvertiserName());
                jlAgentInfo.setAdvertiserStatus(item.getAdvertiserStatus());
                jlAgentInfo.setAuthExpireDate(item.getAuthExpireDate());
                jlAgentInfo.setBindTime(DateUtils.tranDateTime(item.getBindTime(), DateConstant.NORM_DATETIME_PATTERN));
                jlAgentInfo.setBrandCollaborators(JsonUtils.toJson(item.getBrandCollaborators()));
                jlAgentInfo.setBrandOptimizerId(item.getBrandOptimizerId());
                jlAgentInfo.setBrandOptimizerName(item.getBrandOptimizerName());
                jlAgentInfo.setCollaborators(JsonUtils.toJson(item.getCollaborators()));
                jlAgentInfo.setContactName(item.getContactName());
                jlAgentInfo.setCustomerSaleName(item.getCustomerSaleName());
                jlAgentInfo.setFirstAgentCompanyId(item.getFirstAgentCompanyId());
                jlAgentInfo.setFirstAgentCompanyName(item.getFirstAgentCompanyName());
                jlAgentInfo.setFirstAgentId(item.getFirstAgentId());
                jlAgentInfo.setFirstAgentName(item.getFirstAgentName());
                jlAgentInfo.setFirstIndustryName(item.getFirstIndustryName());
                jlAgentInfo.setOptimizerId(item.getOptimizerId());
                jlAgentInfo.setOptimizerName(item.getOptimizerName());
                jlAgentInfo.setSecondIndustryName(item.getSecondIndustryName());
                jlAgentInfo.setSelfOperationTag(item.getSelfOperationTag());
                JlAgentInfoWithBLOBs jlAgentInfoWithBLOBs = jlAgentInfoPersistService
                    .queryByAgentId(item.getAdvertiserId(), item.getFirstAgentCompanyId(), item.getFirstAgentId());
                if (ObjectUtils.isEmpty(jlAgentInfoWithBLOBs)) {
                    jlAgentInfoPersistService.insertSelective(jlAgentInfo);
                } else {
                    jlAgentInfoWithBLOBs.setAdvertiserStatus(item.getAdvertiserStatus());
                    jlAgentInfoPersistService.updateByPrimaryKeySelective(jlAgentInfoWithBLOBs);
                }
            }

        }

    }

    @Override
    public void queryAdvertiserReport(String type) {
        log.info("获取广告主数据");
        List<ThirdTokenConfig> thirdTokenConfigs =
            thirdTokenConfigPersistService.selectByExample(CanlPipEnum.JL.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            List<JlAccountInfo> jlAccountInfos =
                jlAccountInfoPersistService.queryByParentId(thirdTokenConfig.getAccountId());
            for (JlAccountInfo jlAccountInfo : jlAccountInfos) {
                JlAdvertiserReportReq jlAdvertiserReportReq = new JlAdvertiserReportReq();
                jlAdvertiserReportReq.setAdvertiserId(jlAccountInfo.getAdvertiserId());
                if (DateEnum.NOW_DAY.name().equals(type)) {
                    jlAdvertiserReportReq.setStartDate(DateUtils.nowStrDate());
                    jlAdvertiserReportReq.setEndDate(DateUtils.nowStrDate());
                } else {
                    jlAdvertiserReportReq.setStartDate(DateUtils.getPreviousDateStr(3, "yyyy-MM-dd"));
                    jlAdvertiserReportReq.setEndDate(DateUtils.getPreviousDateStr(1, "yyyy-MM-dd"));
                }
                jlAdvertiserReportReq.setPage(0);
                jlAdvertiserReportReq.setPageSize(100);
                dgAdvertiserReport(jlAdvertiserReportReq, thirdTokenConfig.getAccessToken());
            }
        }
    }

    private void dgAdvertiserReport(JlAdvertiserReportReq req, String token) {
        req.setPage(req.getPage() + 1);
        Map map = JsonUtils.toObj(JsonUtils.toJsonSnake(req), Map.class);
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("Access-Token", token);
        String str = httpInvoke.getStr(nacosConfigConfiguration.getJlReportAdvertiserUrl() + "?fields=" + FILED,
            httpHeaders, map);
        JlAdvertiserReportRes objSnake = JsonUtils.toObjSnake(str, JlAdvertiserReportRes.class);
        if (ObjectUtils.isEmpty(objSnake) || objSnake.getCode() != 0) {
            return;
        }
        JlAdvertiserReportRes.AdvertiserReport data = objSnake.getData();
        if (ObjectUtils.isEmpty(data)) {
            return;
        }
        List<JlAdvertiserReportRes.AdvertiserReportItem> list = data.getList();
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        for (JlAdvertiserReportRes.AdvertiserReportItem item : list) {
            JlGgzRecord jlGgzRecord = new JlGgzRecord();
            BeanUtils.copyProperties(item, jlGgzRecord);
            jlGgzRecord.setShowCount(item.getShow());
            jlGgzRecord.setConvertCount(item.getConvert());
            jlGgzRecord.setDayTime(item.getStatDatetime());
            jlGgzRecord.setTbDate(DateUtils.strTranLocalData(item.getStatDatetime(),DateConstant.NORM_DATETIME_PATTERN));
            JlGgzRecord updateJlGgzRecord = jlGgzRecordPersistService.selectByExample(jlGgzRecord.getDayTime(), jlGgzRecord.getAdvertiserId());
            if (ObjectUtils.isEmpty(updateJlGgzRecord)) {
                jlGgzRecordPersistService.insertSelective(jlGgzRecord);
            } else {
                jlGgzRecord.setId(updateJlGgzRecord.getId());
                jlGgzRecordPersistService.updateByPrimaryKeySelective(jlGgzRecord);
            }
            // todo 插入公共报表
            this.buildJLMediaReport(jlGgzRecord);
        }
        this.dgAdvertiserReport(req, token);

    }

    @Async
    public void buildJLMediaReport(JlGgzRecord jlGgzRecord) {
        try {
            ReportMediaAccountDay reportMediaAccountDay = new ReportMediaAccountDay();
            reportMediaAccountDay.setChannelId(1);
            reportMediaAccountDay.setAccountId(jlGgzRecord.getAdvertiserId().toString());
            reportMediaAccountDay.setTbDate(jlGgzRecord.getTbDate());
            reportMediaAccountDay.setClick(jlGgzRecord.getClick());
            reportMediaAccountDay.setSpend(jlGgzRecord.getCost());
            reportMediaAccountDay.setConversion(jlGgzRecord.getConvertCount());
            reportMediaAccountDay.setDeepConversion(jlGgzRecord.getDeepConvert());
            reportMediaAccountDay.setDownloadStart(jlGgzRecord.getDownloadStart());
            reportMediaAccountDay.setDownloadCount(jlGgzRecord.getDownloadFinish());
            reportMediaAccountDay.setClickInstall(jlGgzRecord.getClickInstall());
            reportMediaAccountDay.setActivateCount(jlGgzRecord.getActive());
            reportMediaAccountDay.setRetainCount(jlGgzRecord.getAttributionNextDayOpenCnt());
            reportMediaAccountDay.setKeyCount(jlGgzRecord.getGameAddiction());
            reportMediaAccountDay.setPayFirstCount(jlGgzRecord.getPayCount());
            reportMediaAccountDay.setInAppUv(jlGgzRecord.getInAppUv());
            reportMediaAccountDay.setPayCount(jlGgzRecord.getInAppPay()+jlGgzRecord.getGamePayCount());
            reportMediaAccountDay.setOrderCount(jlGgzRecord.getInAppOrder());
            ReportMediaAccountDay updateReportMedia = reportMediaPersistService.selectByTimeChannelAcc(jlGgzRecord.getTbDate(), 1, reportMediaAccountDay.getAccountId());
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

    /**
     * 递归插入用户数据
     * 
     * @param jlAccountInfoReq
     * @param httpHeaders
     * @param parentId
     */
    private void dgBuildCustomer(JlAccountInfoReq jlAccountInfoReq, HttpHeaders httpHeaders, String parentId) {
        jlAccountInfoReq.setPage(jlAccountInfoReq.getPage() + 1);
        Map map = JsonUtils.toObj(JsonUtils.toJsonSnake(jlAccountInfoReq), Map.class);
        String resCustomer = httpInvoke.getStr(nacosConfigConfiguration.getJlCustomerUrl(), httpHeaders, map);
        JlAccountInfoRes res = JsonUtils.toObjSnake(resCustomer, JlAccountInfoRes.class);
        if (ObjectUtils.isEmpty(res) || ObjectUtils.isEmpty(res.getData())
            || CollectionUtils.isEmpty(res.getData().getList())) {
            return;
        }
        List<JlAccountInfoRes.Advertiser> list = res.getData().getList();
        for (JlAccountInfoRes.Advertiser advertiser : list) {
            JlAccountInfo jlAccountInfo = new JlAccountInfo();
            jlAccountInfo.setParentId(parentId);
            jlAccountInfo.setGztId(jlAccountInfoReq.getCcAccountId());
            jlAccountInfo.setAdvertiserId(advertiser.getAdvertiserId());
            jlAccountInfo.setAdvertiserName(advertiser.getAdvertiserName());
            jlAccountInfo.setAdvertiserType(advertiser.getAdvertiserType());
            JlAccountInfo jlAccount = jlAccountInfoPersistService.queryByPa(parentId, jlAccountInfoReq.getCcAccountId(),
                advertiser.getAdvertiserId());
            if (!ObjectUtils.isEmpty(jlAccount)) {
                continue;
            }
            jlAccountInfoPersistService.insertSelective(jlAccountInfo);
        }
        this.dgBuildCustomer(jlAccountInfoReq, httpHeaders, parentId);
    }
}
