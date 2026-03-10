package com.rxzh.data.manage.service.impl;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.GetObjectRequest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.rxzh.data.api.vivo.VivoService;
import com.rxzh.data.constant.ColumnConstant;
import com.rxzh.data.dto.base.BaseResponse;
import com.rxzh.data.dto.dmp.*;
import com.rxzh.data.dto.vivo.*;
import com.rxzh.data.dto.vivo.v2.PageResponse;
import com.rxzh.data.dto.vivo.v2.VivoApiResponse;
import com.rxzh.data.dto.vivo.v2.req.PageQueryReq;
import com.rxzh.data.dto.vivo.v2.resp.AccountAdvertiserResp;
import com.rxzh.data.dto.vivo.v2.resp.AccountAgentFetchResp;
import com.rxzh.data.dto.vivo.v2.resp.Oauth2TokenResp;
import com.rxzh.data.dto.vivo.v2.resp.PageInfo;
import com.rxzh.data.manage.cache.RxRedisConfiguration;
import com.rxzh.data.manage.config.NacosConfigConfiguration;
import com.rxzh.data.manage.enums.CanlPipEnum;
import com.rxzh.data.manage.enums.DateEnum;
import com.rxzh.data.manage.enums.RespStatusEnum;
import com.rxzh.data.manage.exception.RxDataException;
import com.rxzh.data.manage.exception.vivo.VivoApiException;
import com.rxzh.data.manage.http.HttpInvoke;
import com.rxzh.data.persist.dao.rx.data.model.*;
import com.rxzh.data.persist.service.*;
import com.rxzh.data.utils.DateUtils;
import com.rxzh.data.utils.JsonUtils;
import com.rxzh.data.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.util.ObjectUtils;
import org.springframework.web.util.UriComponentsBuilder;

import javax.validation.constraints.NotNull;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/17 17:39
 */
@Service
@Slf4j
@DubboService
public class VivoServiceImpl implements VivoService, DisposableBean {

    @Autowired
    private ReportMediaPersistService reportMediaPersistService;

    @Autowired
    private VivoAdvEffectPersistService vivoAdvEffectPersistService;

    @Autowired
    private VivoSecondfinanceLogPersistService secondfinanceLogPersistService;

    @Autowired
    private VivoFinanceLogPersistService vivoFinanceLogPersistService;

    @Autowired
    private VivoAccountInfoPersistService vivoAccountInfoPersistService;

    @Autowired
    private ThirdTokenConfigPersistService thirdTokenConfigPersistService;

    @Autowired
    private HttpInvoke httpInvoke;

    @Autowired
    private NacosConfigConfiguration nacosConfigConfiguration;

    private RedisTemplate<String, Object> rxRedisTemplate;

    /**
     * 用于异步执行账号token拉取
     */
    private final ThreadPoolTaskExecutor authExecutor;

    {
        ThreadPoolTaskExecutor threadPoolTaskExecutor = new ThreadPoolTaskExecutor();
        threadPoolTaskExecutor.setCorePoolSize(100);
        threadPoolTaskExecutor.setMaxPoolSize(100);
        threadPoolTaskExecutor.setQueueCapacity(0);
        threadPoolTaskExecutor.setKeepAliveSeconds(60);
        threadPoolTaskExecutor.setAllowCoreThreadTimeOut(true);
        threadPoolTaskExecutor.setWaitForTasksToCompleteOnShutdown(true);
        threadPoolTaskExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        threadPoolTaskExecutor.setThreadNamePrefix("vivo-auth-task-");
        threadPoolTaskExecutor.setAwaitTerminationSeconds(3);
        threadPoolTaskExecutor.initialize();
        authExecutor = threadPoolTaskExecutor;

    }

    @Override
    public void destroy() throws Exception {
        authExecutor.shutdown();
    }

    @Autowired
    @Qualifier(value = RxRedisConfiguration.REDIS_TEMPLATE_NAME)
    public void setRxRedisTemplate(RedisTemplate<String, Object> rxRedisTemplate) {
        this.rxRedisTemplate = rxRedisTemplate;
    }

    @Override
    public void queryOauthToken(String code, String state) {
        String url = "https://marketing-api.vivo.com.cn/openapi/v1/oauth2/token?client_id=" + nacosConfigConfiguration.getVivoClientId() + "&client_secret=" + nacosConfigConfiguration.getVivoClientSecret() + "&grant_type=code&code=" + code;
        String str = httpInvoke.getStr(url, null, null);
        OauthRes objSnake = JsonUtils.toObjSnake(str, OauthRes.class);
        if (!ObjectUtils.isEmpty(objSnake) && !ObjectUtils.isEmpty(objSnake.getData())) {
            OauthRes.OauthToken data = objSnake.getData();
            ThirdTokenConfig thirdTokenConfig = new ThirdTokenConfig();
            thirdTokenConfig.setAccountId(state);
            thirdTokenConfig.setAccessToken(data.getAccessToken());
            thirdTokenConfig.setRefreshToken(data.getRefreshToken());
            thirdTokenConfig.setExpiresIn(data.getTokenDate());
            thirdTokenConfig.setRefreshExpiresIn(data.getRefreshTokenDate());
            thirdTokenConfig.setToken(code);
            thirdTokenConfig.setCanlPip(CanlPipEnum.VIVO.name());
            ThirdTokenConfig updateThirdTokenConfig = thirdTokenConfigPersistService.selectByAccountId(CanlPipEnum.VIVO.name(), state);
            if (ObjectUtils.isEmpty(updateThirdTokenConfig)) {
                try {
                    TwoAccountRes.TwoAccount twoAccount = this.queryTwoAccount(data.getAccessToken(), state);
                    if (!ObjectUtils.isEmpty(twoAccount)) {
                        thirdTokenConfig.setAccountRole(twoAccount.getUuid());
                        thirdTokenConfig.setAccountName(twoAccount.getCompanyName());
                    }
                } catch (Exception e) {
                    log.info("获取二级账户下基础信息异常->", e);
                }
                thirdTokenConfigPersistService.insertSelective(thirdTokenConfig);
            } else {
                thirdTokenConfig.setId(updateThirdTokenConfig.getId());
                thirdTokenConfig.setUpdateTime(DateUtils.localDateNow());
                thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfig);
            }
        }
    }

    /**
     * 之前用state作为授权账号的唯一标识，这版改用vivo返回的uuid,这样代理可以使用同一个授权链接
     *
     * @param code
     * @param state
     * @param requestId
     */
    @Override
    public void v2QueryOauthToken(String code, String state, String requestId) {
        String url = UriComponentsBuilder.fromHttpUrl(nacosConfigConfiguration.getVivoAuthTokenUrl())
                .queryParam("client_id", nacosConfigConfiguration.getVivoClientId())
                .queryParam("client_secret", nacosConfigConfiguration.getVivoClientSecret())
                .queryParam("grant_type", "code")
                .queryParam("code", code)
                .build().toUriString();
        Oauth2TokenResp authTokenResponse = doGetApi(url, Oauth2TokenResp.class);
        //获取代理商信息（如果为授权账号为广告主账号会抛异常）
        String accountAgentFetchUrl = buildVivoUri(nacosConfigConfiguration.getAccountAgentFetchUrl()
                , authTokenResponse.getAccessToken()
                , System.currentTimeMillis()
                , UUID.randomUUID().toString().replace("-", ""));
        AccountAgentFetchResp accountAgentFetchRespResponse = doGetApi(accountAgentFetchUrl, AccountAgentFetchResp.class);
        //根据accountRole（vivo返回的uuid）确认是否存在记录
        ThirdTokenConfig thirdTokenConfigPo =
                thirdTokenConfigPersistService.selectByAccount(CanlPipEnum.VIVO.name(), accountAgentFetchRespResponse.getUuid());
        boolean isExists = true;
        if (Objects.isNull(thirdTokenConfigPo)) {
            isExists = false;
            thirdTokenConfigPo = new ThirdTokenConfig();
            thirdTokenConfigPo.setAccountRole(accountAgentFetchRespResponse.getUuid());
            thirdTokenConfigPo.setCanlPip(CanlPipEnum.VIVO.name());
        }
        thirdTokenConfigPo.setAccountId(accountAgentFetchRespResponse.getName());
        thirdTokenConfigPo.setUpdateTime(DateUtils.localDateNow());
        thirdTokenConfigPo.setAccessToken(authTokenResponse.getAccessToken());
        thirdTokenConfigPo.setRefreshToken(authTokenResponse.getRefreshToken());
        thirdTokenConfigPo.setExpiresIn(authTokenResponse.getTokenDate());
        thirdTokenConfigPo.setRefreshExpiresIn(authTokenResponse.getRefreshTokenDate());
        thirdTokenConfigPo.setToken(code);
        thirdTokenConfigPo.setAccountId(accountAgentFetchRespResponse.getName());
        thirdTokenConfigPo.setAccountName(accountAgentFetchRespResponse.getCompanyName());
        if (isExists) {
            thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfigPo);
        } else {
            thirdTokenConfigPersistService.insertSelective(thirdTokenConfigPo);
        }

        //异步拉取代理商下广告主账号
        String parentUuid = thirdTokenConfigPo.getAccountRole();
        CompletableFuture.runAsync(() -> {
            String accountAdvertiserQueryUrl = buildVivoUri(nacosConfigConfiguration.getAccountAdvertiserUrl()
                    , authTokenResponse.getAccessToken()
                    , System.currentTimeMillis()
                    , UUID.randomUUID().toString().replace("-", ""));
            int pageCount = 1, pageIndex = 1, pageSize = 100, saveCount = 0;
            do {
                PageQueryReq reqParam = new PageQueryReq(pageIndex, pageSize);
                try {
                    PageResponse<AccountAdvertiserResp> resp =
                            doPostPageApi(accountAdvertiserQueryUrl, AccountAdvertiserResp.class, reqParam);
                    PageInfo pageInfo = resp.getPageInfo();
                    pageCount = pageInfo.getPageCount();
                    pageIndex++;
                    handleAccountAdvertiserResult(resp.getList(), parentUuid);
                    saveCount += resp.getList().size();
                    log.info("已拉取代理商账户[{}]下广告主账号[{}]个,request_id[{}]", parentUuid, saveCount + "/" + pageInfo.getRowCount(), requestId);
                } catch (Exception e) {
                    log.error("拉取vivo代理[{}]下广告主账号异常, request_id[{}], 请求参数:[{}]", parentUuid, requestId, reqParam, e);
                }
            } while (pageIndex <= pageCount);
        }, authExecutor).thenRun(() -> log.info("代理商账户[{}]下广告主账号拉取结束,request_id[{}]", parentUuid, requestId));
    }

    /**
     * 处理账户广告主的结果信息，并对账户信息进行更新或新增操作。
     *
     * @param respList   代理商下广告主列表。
     * @param parentUuid 父级UUID，用于关联账户信息的父子关系。
     */
    private void handleAccountAdvertiserResult(List<AccountAdvertiserResp> respList, String parentUuid) {
        //根据uuit查询并更新账号基本信息
        List<String> uuidList =
                respList.stream().map(AccountAdvertiserResp::getUuid).collect(Collectors.toList());

        Map<String, VivoAccountInfoWithBLOBs> existsVivoAccountMap =
                vivoAccountInfoPersistService.queryByUuidListAndLevel(uuidList, 3).stream()
                        .collect(Collectors.toUnmodifiableMap(VivoAccountInfoWithBLOBs::getUuid, Function.identity()));

        //todo batch
        for (AccountAdvertiserResp accountAdvertiserResp : respList) {
            VivoAccountInfoWithBLOBs po = existsVivoAccountMap.get(accountAdvertiserResp.getUuid());
            boolean isExists = true;
            if (Objects.isNull(po)) {
                isExists = false;
                po = new VivoAccountInfoWithBLOBs();
                po.setUuid(accountAdvertiserResp.getUuid());
            }
            po.setLevel(3);
            po.setName(accountAdvertiserResp.getName());
            po.setStatus(accountAdvertiserResp.getStatus());
            po.setParentId(parentUuid);
            if (isExists) {
                vivoAccountInfoPersistService.updateByPrimaryKeySelective(po);
            } else {
                vivoAccountInfoPersistService.insertSelective(po);
            }
        }
    }

    public String buildVivoUri(String baseUrl, String accessToken, long timestamp, String nonce) {
        return UriComponentsBuilder.fromHttpUrl(baseUrl)
                .queryParam("access_token", accessToken)
                .queryParam("timestamp", timestamp)
                .queryParam("nonce", nonce).build().toUriString();
    }

    /**
     * 如果需要拿到api返回，则可以捕获VivoApiException
     *
     * @param url
     * @param clazz
     * @param <T>
     * @return
     */
    public <T> PageResponse<T> doPostPageApi(String url, Class<T> clazz, Object jsonBody) {
        TypeFactory typeFactory = JsonUtils.defaultTypeFactory();
        JavaType javaType = typeFactory
                .constructParametricType(VivoApiResponse.class,
                        typeFactory.constructParametricType(PageResponse.class, clazz));
        return executeVivoApi(HttpMethod.POST, url, javaType, JsonUtils.toJson(jsonBody));
    }

    /**
     * 如果需要拿到api返回，则可以捕获VivoApiException
     *
     * @param url
     * @param clazz
     * @param <T>
     * @return
     */
    public <T> T doGetApi(String url, Class<T> clazz) {
        JavaType javaType = JsonUtils.defaultTypeFactory()
                .constructParametricType(VivoApiResponse.class, clazz);
        return executeVivoApi(HttpMethod.GET, url, javaType, null);
    }

    private <T> T executeVivoApi(@NotNull HttpMethod method, String url, JavaType javaType, String body) {
        String respStr;
        if (Objects.equals(method, HttpMethod.GET)) {
            respStr = httpInvoke.getStr(url, null, null);
        } else {
            respStr = httpInvoke.postJson(url, null, body);
        }
        VivoApiResponse<T> response;
        try {
            response = JsonUtils.toObjThrowException(respStr, javaType);
        } catch (Exception e) {
            log.error("vivo api execute exception", e);
            throw new RuntimeException("vivo授权异常", e);
        }
        if (!response.isSuccess()) {
            VivoApiException vivoApiException = new VivoApiException(response);
            log.error(vivoApiException.getMessage());
            throw new VivoApiException(response);
        }
        return response.getData();
    }

    @Override
    public void queryToken(VivoTokenReq vivoTokenReq) {
        log.info("获取vivo token");
        List<ThirdTokenConfig> thirdTokenConfigs =
                thirdTokenConfigPersistService.selectByExample(CanlPipEnum.VIVO.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            vivoTokenReq.setClientId(nacosConfigConfiguration.getVivoClientId());
            vivoTokenReq.setClientSecret(nacosConfigConfiguration.getVivoClientSecret());
            vivoTokenReq.setRefreshToken(thirdTokenConfig.getRefreshToken());
            String str = httpInvoke.getStr(nacosConfigConfiguration.getVivoTokenUrl(), null,
                    JsonUtils.toObj(JsonUtils.toJsonSnake(vivoTokenReq), Map.class));
            BaseResponse obj = JsonUtils.toObj(str, BaseResponse.class);
            if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
                throw new RxDataException(RespStatusEnum.FAILURE.getValue(), "获取vivo token信息失败");
            }
            VivoTokenRes res = JsonUtils.toObjSnake(JsonUtils.toJson(obj.getData()), VivoTokenRes.class);
            log.info("获取vivo响应转换数据->{}", JsonUtils.toJson(res));
            thirdTokenConfig.setClientId(nacosConfigConfiguration.getVivoClientId());
            thirdTokenConfig.setAccessToken(res.getAccessToken());
            thirdTokenConfig.setRefreshToken(res.getRefreshToken());
            thirdTokenConfig.setExpiresIn(res.getTokenDate());
            thirdTokenConfig.setRefreshExpiresIn(res.getRefreshTokenDate());
            thirdTokenConfig.setUpdateTime(DateUtils.localDateNow());
            thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfig);
        }

    }

    @Override
    public void queryAccountBalance() {
        log.info("查询账户金额信息");
        List<ThirdTokenConfig> thirdTokenConfigs =
                thirdTokenConfigPersistService.selectByExample(CanlPipEnum.VIVO.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            List<VivoAccountInfoWithBLOBs> vivos =
                    vivoAccountInfoPersistService.queryByParentId(thirdTokenConfig.getAccountRole());
            if (CollectionUtils.isEmpty(vivos)) {
                continue;
            }
            vivos.forEach(vivoAccountInfo -> {
                String str = httpInvoke
                        .getStr(this.fetchZjUrl(thirdTokenConfig.getAccessToken(), vivoAccountInfo.getUuid()), null, null);
                AccountFetchRes obj = JsonUtils.toObj(str, AccountFetchRes.class);
                if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0 || ObjectUtils.isEmpty(obj.getData())) {
                    log.info("查询账户信息失败 账户父级id->[{}]  账户uuid->[{}]", thirdTokenConfig.getAccountRole(),
                            vivoAccountInfo.getUuid());
                    return;
                }
                AccountFetchRes.AccountFetch data = obj.getData();
                vivoAccountInfo.setDailyBudget(data.getDailyBudget());
                vivoAccountInfo.setMinDailyBudget(data.getMinDailyBudget());
                vivoAccountInfo.setMaxDailyBudget(data.getMaxDailyBudget());
                vivoAccountInfo.setMinDailyBudgetThreshold(data.getMinDailyBudgetThreshold());
                vivoAccountInfo.setBalance(data.getBalance());
                vivoAccountInfo.setDisAppstoreBalance(data.getDisAppstoreBalance());
                vivoAccountInfo.setDisLeagueBalance(data.getDisLeagueBalance());
                vivoAccountInfo.setDisFeedBalance(data.getDisFeedBalance());
                vivoAccountInfo.setDisGeneralBalance(data.getDisGeneralBalance());
                vivoAccountInfo.setDailyExpend(data.getDailyExpend());
                vivoAccountInfo.setDailyBudgetChangeLimit(data.getDailyBudgetChangeLimit());
                vivoAccountInfoPersistService.updateByPrimaryKeySelective(vivoAccountInfo);
            });
            //查询二代下属广告主

        }

    }

    private String fetchZjUrl(String token, String advertiserId) {
        String url = nacosConfigConfiguration.getAccountFetchzjUrl() + "?access_token=" + token + "&timestamp="
                + System.currentTimeMillis() + "&nonce=" + UUID.randomUUID().toString().replace("-", "") + "&advertiser_id="
                + advertiserId;
        return url;
    }

    @Override
    public void queryAdvertiser() {
        log.info("查询二代下属广告主信息");
        List<ThirdTokenConfig> thirdTokenConfigs =
                thirdTokenConfigPersistService.selectByExample(CanlPipEnum.VIVO.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            // Todo 查询父级账户信息
/*            TwoAccountRes.TwoAccount twoAccount =
                    this.queryTwoAccount(thirdTokenConfig.getAccessToken(), thirdTokenConfig.getAccountId());*/
            AccountAdvertiserReq accountAdvertiserReq = new AccountAdvertiserReq();
            accountAdvertiserReq.setPageIndex(0);
            accountAdvertiserReq.setPageSize(100);
            this.dgAccountInfo(accountAdvertiserReq, thirdTokenConfig);
        }
    }

    private void dgAccountInfo(AccountAdvertiserReq accountAdvertiserReq, ThirdTokenConfig thirdTokenConfig) {
        accountAdvertiserReq.setPageIndex(accountAdvertiserReq.getPageIndex() + 1);
        String res = httpInvoke.postJson(
                this.acUrl(thirdTokenConfig.getAccessToken(), UUID.randomUUID().toString().replace("-", "")), null,
                JsonUtils.toJson(accountAdvertiserReq));
        AccountAdvertiserRes obj = JsonUtils.toObj(res, AccountAdvertiserRes.class);
        if (ObjectUtils.isEmpty(obj) || ObjectUtils.isEmpty(obj.getData())) {
            return;
        }
        AccountAdvertiserRes.AccountAdvertise data = obj.getData();
        List<AccountAdvertiserRes.AccountAdvertiseItem> list = data.getList();
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        list.forEach(accountAdvertiseItem -> {
            VivoAccountInfoWithBLOBs vivoAccountInfo = new VivoAccountInfoWithBLOBs();
            vivoAccountInfo.setLevel(3);
            vivoAccountInfo.setName(accountAdvertiseItem.getName());
            vivoAccountInfo.setUuid(accountAdvertiseItem.getUuid());
            vivoAccountInfo.setStatus(accountAdvertiseItem.getStatus());
            vivoAccountInfo.setParentId(thirdTokenConfig.getAccountRole());
            VivoAccountInfoWithBLOBs vivoAc =
                    vivoAccountInfoPersistService.queryByUuid(accountAdvertiseItem.getUuid(), 3);
            if (!ObjectUtils.isEmpty(vivoAc)) {
                vivoAc.setStatus(accountAdvertiseItem.getStatus());
                vivoAccountInfoPersistService.updateByPrimaryKeySelective(vivoAc);
            } else {
                vivoAccountInfoPersistService.insertSelective(vivoAccountInfo);
            }
        });
        this.dgAccountInfo(accountAdvertiserReq, thirdTokenConfig);
    }


    public String acUrl(String token, String uid) {
        String url = nacosConfigConfiguration.getAccountAdvertiserUrl() + "?access_token=" + token + "&timestamp="
                + System.currentTimeMillis() + "&nonce=" + uid;
        return url;
    }

    @Override
    public TwoAccountRes.TwoAccount queryTwoAccount(String token, String advertiserId) {
        log.info("获取二代账号余额");
        String url = nacosConfigConfiguration.getAccountBalanceUrl() + "?access_token=" + token + "&timestamp="
                + System.currentTimeMillis() + "&nonce=" + UUID.randomUUID().toString().replace("-", "") + "&advertiser_id="
                + advertiserId;
        String str = httpInvoke.getStr(url, null, null);
        TwoAccountRes obj = JsonUtils.toObj(str, TwoAccountRes.class);
        if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
            throw new RxDataException(RespStatusEnum.FAILURE.getValue(), str);
        }
        TwoAccountRes.TwoAccount data = obj.getData();
        VivoAccountInfoWithBLOBs vivoAccount =
                vivoAccountInfoPersistService.queryByUuid(data.getUuid(), data.getLevel());
        VivoAccountInfoWithBLOBs vivoAccountInfo = new VivoAccountInfoWithBLOBs();
        vivoAccountInfo.setLevel(data.getLevel());
        vivoAccountInfo.setName(data.getAccountName());
        vivoAccountInfo.setCompanyName(data.getCompanyName());
        vivoAccountInfo.setUuid(data.getUuid());
        vivoAccountInfo.setCashBalance(data.getCashBalance().toString());
        vivoAccountInfo.setCompanyName(data.getCompanyName());
        vivoAccountInfo.setDiscountBalance(data.getDiscountBalance().toString());
        vivoAccountInfo.setSubaccountReject(data.getSubaccountReject());
        vivoAccountInfo.setSubaccountPass(data.getSubaccountPass());
        vivoAccountInfo.setSubaccountReviewing(data.getSubaccountReviewing());
        if (!ObjectUtils.isEmpty(vivoAccount)) {
            vivoAccountInfo.setId(vivoAccount.getId());
            vivoAccountInfoPersistService.updateByPrimaryKeySelective(vivoAccountInfo);
        } else {
            vivoAccountInfoPersistService.insertSelective(vivoAccountInfo);
        }
        return data;
    }

    @Override
    public OneAccountRes.OneAccount queryOneAccount() {
        log.info("查询一类广告主信息");
        String token = rxRedisTemplate.opsForValue().get(ColumnConstant.VIVO_RX).toString();
        String url = nacosConfigConfiguration.getAccountFetchUrl() + "?access_token=" + token + "&timestamp="
                + System.currentTimeMillis() + "&nonce=" + UUID.randomUUID().toString().replace("-", "") + "&advertiser_id="
                + "0d73133c4dee03cbb611";
        String str = httpInvoke.getStr(url, null, null);
        OneAccountRes obj = JsonUtils.toObj(str, OneAccountRes.class);
        if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
            throw new RxDataException(RespStatusEnum.FAILURE.getValue(), str);
        }
        OneAccountRes.OneAccount data = obj.getData();
        VivoAccountInfoWithBLOBs vivoAccountInfo = new VivoAccountInfoWithBLOBs();
        vivoAccountInfo.setName(data.getName());
        vivoAccountInfo.setLevel(data.getLevel());
        vivoAccountInfo.setCompanyName(data.getCompanyName());
        vivoAccountInfo.setUuid(data.getUuid());
        vivoAccountInfo.setStatus(data.getStatus());
        vivoAccountInfo.setDailyBudget(data.getDailyBudget());
        vivoAccountInfo.setMinDailyBudget(data.getMinDailyBudget());
        vivoAccountInfo.setMaxDailyBudget(data.getMaxDailyBudget());
        vivoAccountInfo.setMinDailyBudgetThreshold(data.getMinDailyBudgetThreshold());
        vivoAccountInfo.setBalance(data.getBalance());
        vivoAccountInfo.setDisLeagueBalance(data.getDisLeagueBalance());
        vivoAccountInfo.setDisAppstoreBalance(data.getDisAppstoreBalance());
        vivoAccountInfo.setDisFeedBalance(data.getDisFeedBalance());
        vivoAccountInfo.setDisGeneralBalance(data.getDisGeneralBalance());
        vivoAccountInfo.setBusinessLicenseNo(data.getBusinessLicenseNo());
        vivoAccountInfo.setBusinessLicenseScan(data.getBusinessLicenseScan());
        vivoAccountInfo.setIdCardNo(data.getIdCardNo());
        vivoAccountInfo.setIdCardFront(data.getIdCardFront());
        vivoAccountInfo.setPlatform(data.getPlatform());
        vivoAccountInfo.setCreateTimeBus(DateUtils.formatTimestamp(data.getCreateTime()));
        vivoAccountInfo.setType(data.getType());
        vivoAccountInfo.setDailyBudgetState(data.getDailyBudgetState());
        vivoAccountInfo.setRegisterSource(data.getRegisterSource());
        vivoAccountInfo.setAuditState(data.getAuditState());
        VivoAccountInfoWithBLOBs vivoAccountInfoWithBLOBs =
                vivoAccountInfoPersistService.queryByUuid("0d73133c4dee03cbb611", 0);
        if (ObjectUtils.isEmpty(vivoAccountInfoWithBLOBs)) {
            vivoAccountInfoPersistService.insertSelective(vivoAccountInfo);
        } else {
            vivoAccountInfo.setId(vivoAccountInfoWithBLOBs.getId());
            vivoAccountInfoPersistService.updateByPrimaryKeySelective(vivoAccountInfo);
        }
        return data;
    }

    @Override
    @SuppressWarnings("all")
    public void queryOneAdvertiser() {
        log.info("查询一代账户下的广告主信息");
        String token = rxRedisTemplate.opsForValue().get(ColumnConstant.VIVO_RX).toString();
        OneAccountRes.OneAccount oneAccount = this.queryOneAccount();
        AccountAdvertiserReq accountAdvertiserReq = new AccountAdvertiserReq();
        accountAdvertiserReq.setPageIndex(1);
        accountAdvertiserReq.setPageSize(100);
        String res = httpInvoke.postJson(this.acUrl(token, UUID.randomUUID().toString().replace("-", "")), null,
                JsonUtils.toJson(accountAdvertiserReq));
        AccountAdvertiserRes obj = JsonUtils.toObj(res, AccountAdvertiserRes.class);
        if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
            throw new RxDataException(RespStatusEnum.FAILURE.getValue(), res);
        }
        AccountAdvertiserRes.AccountAdvertise data = obj.getData();
        List<AccountAdvertiserRes.AccountAdvertiseItem> list = data.getList();
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        AccountAdvertiserRes.AccountAdvertisePageInfo pageInfo = data.getPageInfo();
        int pageCount = pageInfo.getPageCount();
        for (int i = 1; i <= pageCount; i++) {
            AccountAdvertiserReq accountAdvertiserReq2 = new AccountAdvertiserReq();
            accountAdvertiserReq2.setPageIndex(i);
            accountAdvertiserReq2.setPageSize(100);
            String res2 = httpInvoke.postJson(this.acUrl(token, UUID.randomUUID().toString().replace("-", "")), null,
                    JsonUtils.toJson(accountAdvertiserReq2));
            AccountAdvertiserRes obj2 = JsonUtils.toObj(res2, AccountAdvertiserRes.class);
            AccountAdvertiserRes.AccountAdvertise data2 = obj2.getData();
            List<AccountAdvertiserRes.AccountAdvertiseItem> list2 = data2.getList();
            list2.forEach(accountAdvertiseItem -> {
                VivoAccountInfoWithBLOBs vivoAccountInfo = new VivoAccountInfoWithBLOBs();
                vivoAccountInfo.setLevel(3);
                vivoAccountInfo.setName(accountAdvertiseItem.getName());
                vivoAccountInfo.setUuid(accountAdvertiseItem.getUuid());
                vivoAccountInfo.setStatus(accountAdvertiseItem.getStatus());
                vivoAccountInfo.setParentId(oneAccount.getUuid());
                VivoAccountInfoWithBLOBs vivoAc =
                        vivoAccountInfoPersistService.queryByUuid(accountAdvertiseItem.getUuid(), 3);
                if (!ObjectUtils.isEmpty(vivoAc)) {
                    vivoAc.setStatus(accountAdvertiseItem.getStatus());
                    vivoAccountInfoPersistService.updateByPrimaryKeySelective(vivoAc);
                } else {
                    vivoAccountInfoPersistService.insertSelective(vivoAccountInfo);
                }
            });
        }
    }

    @Override
    public void queryPageFinance(VivoQueryFoundsReq vivoFinanceLogReq) {
        vivoFinanceLogReq.setType("all");
        String previousDateStr = DateUtils.getPreviousDateStr(1, "yyyy-MM-dd");
        if (StringUtils.isBlank(vivoFinanceLogReq.getStartDate())) {
            vivoFinanceLogReq.setStartDate(previousDateStr);
        }
        if (StringUtils.isBlank(vivoFinanceLogReq.getEndDate())) {
            vivoFinanceLogReq.setEndDate(previousDateStr);
        }
        log.info("获取账户下广告主每日流水请求->{}", JsonUtils.toJson(vivoFinanceLogReq));
        List<ThirdTokenConfig> thirdTokenConfigs =
                thirdTokenConfigPersistService.selectByExample(CanlPipEnum.VIVO.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            if ("0d73133c4dee03cbb611".equals(thirdTokenConfig.getAccountRole())) {
                continue;
            }
            List<VivoAccountInfoWithBLOBs> vivoAccountInfoWithBLOBs =
                    vivoAccountInfoPersistService.queryByParentId(thirdTokenConfig.getAccountRole());
            if (CollectionUtils.isEmpty(vivoAccountInfoWithBLOBs)) {
                continue;
            }
            for (VivoAccountInfoWithBLOBs vivoAccountInfo : vivoAccountInfoWithBLOBs) {
                String resFound =
                        httpInvoke.postJson(this.foundsUrl(thirdTokenConfig.getAccessToken(), vivoAccountInfo.getUuid()),
                                null, JsonUtils.toJson(vivoFinanceLogReq));
                VivoQueryFoundsRes obj = JsonUtils.toObj(resFound, VivoQueryFoundsRes.class);
                if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
                    log.error("获取账户下广告主异常数据->{}", resFound);
                    continue;
                }
                VivoQueryFoundsRes.VivoQueryFoundData data = obj.getData();
                if (CollectionUtils.isEmpty(data.getList())) {
                    continue;
                }
                VivoQueryFoundsRes.VivoFinancePageInfo pageInfo = data.getPageInfo();
                int pageCount = pageInfo.getPageCount();
                for (int i = 1; i <= pageCount; i++) {
                    vivoFinanceLogReq.setPageIndex(i);
                    resFound = httpInvoke.postJson(
                            this.foundsUrl(thirdTokenConfig.getAccessToken(), vivoAccountInfo.getUuid()), null,
                            JsonUtils.toJson(vivoFinanceLogReq));
                    obj = JsonUtils.toObj(resFound, VivoQueryFoundsRes.class);
                    List<VivoQueryFoundsRes.VivoFinanceIterm> list = obj.getData().getList();
                    if (CollectionUtils.isEmpty(list)) {
                        continue;
                    }
                    list.forEach(vivoFinanceIterm -> {
                        VivoFinanceLog vivoFinanceLog = new VivoFinanceLog();
                        vivoFinanceLog.setParentId(thirdTokenConfig.getAccountRole());
                        vivoFinanceLog.setName(vivoAccountInfo.getName());
                        vivoFinanceLog.setUuid(vivoAccountInfo.getUuid());
                        vivoFinanceLog.setLevel(vivoAccountInfo.getLevel());
                        vivoFinanceLog.setCreateDate(DateUtils.formatTimestamp(vivoFinanceIterm.getDate()));
                        vivoFinanceLog.setAccountType(vivoFinanceIterm.getAccountType());
                        vivoFinanceLog.setIncome(vivoFinanceIterm.getIncome());
                        vivoFinanceLog.setExpense(vivoFinanceIterm.getExpense());
                        vivoFinanceLog.setBalance(vivoFinanceIterm.getBalance());
                        vivoFinanceLog.setStatus(vivoAccountInfo.getStatus());
                        vivoFinanceLogPersistService.insertSelective(vivoFinanceLog);
                    });
                }
            }
        }
    }

    @Override
    public void queryTwoPageFinance(VivoQueryTransfersReq vivoQueryTransfersReq) {
        String previousDateStr = DateUtils.getPreviousDateStr(1, "yyyy-MM-dd");
        if (StringUtils.isBlank(vivoQueryTransfersReq.getStartDate())) {
            vivoQueryTransfersReq.setStartDate(previousDateStr);
        }
        if (StringUtils.isBlank(vivoQueryTransfersReq.getEndDate())) {
            vivoQueryTransfersReq.setEndDate(previousDateStr);
        }
        log.info("查询二代账户下流水请求->{}", JsonUtils.toJson(vivoQueryTransfersReq));
        List<ThirdTokenConfig> thirdTokenConfigs =
                thirdTokenConfigPersistService.selectByExample(CanlPipEnum.VIVO.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            if ("0d73133c4dee03cbb611".equals(thirdTokenConfig.getAccountRole())) {
                continue;
            }
            String str = httpInvoke.postJson(this.transfersUrl(thirdTokenConfig.getAccessToken()), null,
                    JsonUtils.toJson(vivoQueryTransfersReq));
            VivoQueryTransfersRes obj = JsonUtils.toObj(str, VivoQueryTransfersRes.class);
            if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
                log.error("查询二代账户下异常数据->{}", str);
            }
            VivoQueryTransfersRes.VivoQueryTran data = obj.getData();
            if (ObjectUtils.isEmpty(data) || CollectionUtils.isEmpty(data.getList())) {
                continue;
            }
            final Integer pageCount = data.getPageInfo().getPageCount();
            for (int i = 1; i <= pageCount; i++) {
                vivoQueryTransfersReq.setPageIndex(i);
                str = httpInvoke.postJson(this.transfersUrl(thirdTokenConfig.getAccessToken()), null,
                        JsonUtils.toJson(vivoQueryTransfersReq));
                obj = JsonUtils.toObj(str, VivoQueryTransfersRes.class);
                if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
                    log.error("查询明细二代账户下异常数据->{}", str);
                    continue;
                }
                data = obj.getData();
                if (CollectionUtils.isEmpty(data.getList())) {
                    continue;
                }
                List<VivoQueryTransfersRes.VivoQueryTranItem> list = data.getList();
                for (VivoQueryTransfersRes.VivoQueryTranItem vivoQueryTranItem : list) {
                    VivoSecondfinanceLog vivoSecondfinanceLog = new VivoSecondfinanceLog();
                    vivoSecondfinanceLog.setParentId(thirdTokenConfig.getAccountRole());
                    vivoSecondfinanceLog.setName(vivoQueryTranItem.getName());
                    vivoSecondfinanceLog.setAmountType(vivoQueryTranItem.getAmountType());
                    vivoSecondfinanceLog.setAccountId(vivoQueryTranItem.getAccountId());
                    vivoSecondfinanceLog.setCompanyName(vivoQueryTranItem.getCompanyName());
                    vivoSecondfinanceLog.setTransferAmount(vivoQueryTranItem.getTransferAmount());
                    vivoSecondfinanceLog.setTransferType(vivoQueryTranItem.getTransferType());
                    vivoSecondfinanceLog.setApplyTime(DateUtils.formatTimestamp(vivoQueryTranItem.getApplyTime()));
                    vivoSecondfinanceLog.setStatus(vivoQueryTranItem.getStatus());
                    vivoSecondfinanceLog.setMediaType(vivoQueryTranItem.getMediaType());
                    secondfinanceLogPersistService.insertSelective(vivoSecondfinanceLog);
                }

            }

        }

    }

    @Override
    public void callBackReport(String type) {
        List<ThirdTokenConfig> thirdTokenConfigs =
                thirdTokenConfigPersistService.selectByExample(CanlPipEnum.VIVO.name());
        for (ThirdTokenConfig thirdTokenConfig : thirdTokenConfigs) {
            List<VivoAccountInfoWithBLOBs> vivoAccountInfoWithBLOBs =
                    vivoAccountInfoPersistService.queryByParentId(thirdTokenConfig.getAccountRole());
            if (CollectionUtils.isEmpty(vivoAccountInfoWithBLOBs)) {
                continue;
            }
            for (VivoAccountInfoWithBLOBs vivoAccountInfo : vivoAccountInfoWithBLOBs) {
                AdvertisingReportReq advertisingReportReq = new AdvertisingReportReq();
                String previousDateStr = DateUtils.getPreviousDateStr(1, "yyyyMMdd");
                if (DateEnum.NOW_DAY.name().equals(type)) {
                    previousDateStr = DateUtils.nowStrTime();
                    advertisingReportReq.setStartDate(previousDateStr);
                    advertisingReportReq.setEndDate(previousDateStr);
                } else {
                    advertisingReportReq.setStartDate(previousDateStr);
                    advertisingReportReq.setEndDate(previousDateStr);
                }
                advertisingReportReq.setPageSize(100);
                advertisingReportReq.setSummaryType("DAY");
                advertisingReportReq.setLevel("ACCOUNT");
                this.dgBuildAdstatement(advertisingReportReq, vivoAccountInfo, thirdTokenConfig);
            }

        }
    }


    @Async
    public void buildMediaReport(VivoAdvEffect vivoAdvEffect) {
        try {
            ReportMediaAccountDay reportMediaAccountDay = new ReportMediaAccountDay();
            reportMediaAccountDay.setChannelId(CanlPipEnum.VIVO.getKey());
            reportMediaAccountDay.setAccountId(vivoAdvEffect.getAdvertiserId());
            reportMediaAccountDay.setTbDate(vivoAdvEffect.getTbDate());
            reportMediaAccountDay.setImpression(vivoAdvEffect.getShowCount());
            reportMediaAccountDay.setClick(vivoAdvEffect.getClickCount());
            reportMediaAccountDay.setSpend(vivoAdvEffect.getSpent());
            reportMediaAccountDay.setDownloadCount(vivoAdvEffect.getDownloadCount());
            reportMediaAccountDay.setActivateCount(vivoAdvEffect.getBackActivateCount());
            reportMediaAccountDay.setRegisterCount(vivoAdvEffect.getBackRegisterCount());
            reportMediaAccountDay.setRetainCount(vivoAdvEffect.getCustomRetainCount());
            ReportMediaAccountDay updateReportMedia = reportMediaPersistService.selectByTimeChannelAcc(reportMediaAccountDay.getTbDate(), CanlPipEnum.VIVO.getKey(), reportMediaAccountDay.getAccountId());
            if (ObjectUtils.isEmpty(updateReportMedia)) {
                reportMediaPersistService.insertSelective(reportMediaAccountDay);
            } else {
                reportMediaAccountDay.setId(updateReportMedia.getId());
                reportMediaAccountDay.setUpdateTime(DateUtils.localDateNow());
                reportMediaPersistService.updateByPrimaryKeySelective(reportMediaAccountDay);
            }
        } catch (Exception e) {
            log.info("插入公共报表异常->", e);
        }
    }

    /**
     * 递归获取数据
     *
     * @param advertisingReportReq
     * @param vivoAccountInfo
     * @param thirdTokenConfig
     */
    private void dgBuildAdstatement(AdvertisingReportReq advertisingReportReq, VivoAccountInfoWithBLOBs vivoAccountInfo,
                                    ThirdTokenConfig thirdTokenConfig) {
        String str =
                httpInvoke.postJson(this.buildAdstatementUrl(thirdTokenConfig.getAccessToken(), vivoAccountInfo.getUuid()),
                        null, JsonUtils.toJson(advertisingReportReq));

        AdvertisingReportRes obj = JsonUtils.toObj(str, AdvertisingReportRes.class);
        if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
            return;
        }
        if (ObjectUtils.isEmpty(obj.getData()) || CollectionUtils.isEmpty(obj.getData().getItems())) {
            return;
        }
        AdvertisingReportRes.AdvertisingReport data = obj.getData();
        this.buildReportData(data.getItems(), advertisingReportReq, thirdTokenConfig);
        advertisingReportReq.setLastId(data.getLastId());
        this.dgBuildAdstatement(advertisingReportReq, vivoAccountInfo, thirdTokenConfig);
    }

    private String buildAdstatementUrl(String token, String advertiserId) {
        return nacosConfigConfiguration.getQueryAdstatementUrl() + "?access_token=" + token + "&timestamp="
                + System.currentTimeMillis() + "&nonce=" + UUID.randomUUID().toString().replace("-", "") + "&advertiser_id="
                + advertiserId;
    }

    private void buildReportData(List<AdvertisingReportRes.AdvertisingReportItem> list,
                                 AdvertisingReportReq advertisingReportReq, ThirdTokenConfig thirdTokenConfig) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        for (AdvertisingReportRes.AdvertisingReportItem advertisingReportItem : list) {
            VivoAdvEffect vivoAdvEffect = new VivoAdvEffect();
            vivoAdvEffect.setParentId(thirdTokenConfig.getAccountRole());
            vivoAdvEffect.setStartDate(advertisingReportReq.getStartDate());
            vivoAdvEffect.setSummaryType(advertisingReportReq.getSummaryType());
            vivoAdvEffect.setAdvLevel(advertisingReportReq.getLevel());
            BeanUtils.copyProperties(advertisingReportItem, vivoAdvEffect);
            vivoAdvEffect.setcDownloadCount(advertisingReportItem.getCDownloadCount());
            vivoAdvEffect.setcFastappPay(advertisingReportItem.getCFastappPay());
            vivoAdvEffect.setcPersonalizedEvents(advertisingReportItem.getCPersonalizedEvents());
            vivoAdvEffect.setcNormalActivateCount(advertisingReportItem.getCNormalActivateCount());
            vivoAdvEffect.setcCreditCount(advertisingReportItem.getCCreditCount());
            vivoAdvEffect.setcInstallDoneCount(advertisingReportItem.getCInstallDoneCount());
            vivoAdvEffect.setcReactivationRetentionCount(advertisingReportItem.getCReactivationRetentionCount());
            vivoAdvEffect.setcTaCount(advertisingReportItem.getCTaCount());
            vivoAdvEffect.setcPayOneTimeAmount(advertisingReportItem.getCPayOneTimeAmount());
            vivoAdvEffect.setcPayOneTimeCount(advertisingReportItem.getCPayOneTimeCount());
            vivoAdvEffect.setTbDate(DateUtils.tranFromLocal(vivoAdvEffect.getReportDate()));
            VivoAdvEffect updateVivoAdvEffect = vivoAdvEffectPersistService.queryByTimeAndAccountId(vivoAdvEffect.getReportDate(), vivoAdvEffect.getAdvertiserId());
            if (ObjectUtils.isEmpty(updateVivoAdvEffect)) {
                vivoAdvEffectPersistService.insertSelective(vivoAdvEffect);
            } else {
                vivoAdvEffect.setId(updateVivoAdvEffect.getId());
                vivoAdvEffectPersistService.updateByPrimaryKeySelective(vivoAdvEffect);
            }
            this.buildMediaReport(vivoAdvEffect);
        }

    }

    private String transfersUrl(String token) {
        return nacosConfigConfiguration.getQueryTransfersUrl() + "?access_token=" + token + "&timestamp="
                + System.currentTimeMillis() + "&nonce=" + UUID.randomUUID().toString().replace("-", "");
    }

    private String foundsUrl(String token, String advertiserId) {
        return nacosConfigConfiguration.getQueryFoundsUrl() + "?access_token=" + token + "&timestamp="
                + System.currentTimeMillis() + "&nonce=" + UUID.randomUUID().toString().replace("-", "") + "&advertiser_id="
                + advertiserId;

    }


    private String uploadUrl(String token, String advertiserId) {
        return nacosConfigConfiguration.getVivoUploadUrl() + "?access_token=" + token + "&timestamp="
                + System.currentTimeMillis() + "&nonce=" + UUID.randomUUID().toString().replace("-", "") + "&advertiser_id="
                + advertiserId;
    }

    private String createUrl(String token, String advertiserId) {
        return nacosConfigConfiguration.getVivoCreateUrl() + "?access_token=" + token + "&timestamp="
                + System.currentTimeMillis() + "&nonce=" + UUID.randomUUID().toString().replace("-", "") + "&advertiser_id="
                + advertiserId;
    }

    private String queryUrl(String token, String advertiserId) {
        return nacosConfigConfiguration.getVivoQueryUrl() + "?access_token=" + token + "&timestamp="
                + System.currentTimeMillis() + "&nonce=" + UUID.randomUUID().toString().replace("-", "") + "&advertiser_id="
                + advertiserId;
    }

    private String updateUrl(String token, String advertiserId) {
        return nacosConfigConfiguration.getVivoUpdateUrl() + "?access_token=" + token + "&timestamp="
                + System.currentTimeMillis() + "&nonce=" + UUID.randomUUID().toString().replace("-", "") + "&advertiser_id="
                + advertiserId;
    }

    @Override
    public BaseResponse<String> upload(CrowdBagUploadRequest crowdBagUploadRequest) {
        log.info("上传人群包文件");
        String token = vivoAccountInfoPersistService.queryToken(crowdBagUploadRequest.getAdvertiserId());
        OSS ossClient = new OSSClientBuilder().build(nacosConfigConfiguration.getEndpoint(), nacosConfigConfiguration.getAccessKeyId(), nacosConfigConfiguration.getAccessKeySecret());
        // 下载文件到本地临时目录
        File tempFile = null;
        try {
            tempFile = File.createTempFile("oss-download-", ".txt");
            ossClient.getObject(new GetObjectRequest(nacosConfigConfiguration.getBucketName(), crowdBagUploadRequest.getOssPath()), tempFile);
            // 构建请求参数
            MultiValueMap multiValueMap = new LinkedMultiValueMap();
            multiValueMap.add("file", tempFile);
            multiValueMap.add("md5", crowdBagUploadRequest.getMd5());
            String res = httpInvoke.postFile(this.uploadUrl(token, crowdBagUploadRequest.getAdvertiserId()), null, multiValueMap);
            BaseResponse<String> obj = JsonUtils.toObj(res, new TypeReference<BaseResponse<String>>() {});
            if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
                throw new RxDataException(RespStatusEnum.FAILURE.getValue(), "推送人群包到媒体异常");
            }
            return obj;
        } catch (IOException e) {
            log.error("下载OSS文件失败", e);
            throw new RxDataException(RespStatusEnum.FAILURE.getValue(), "下载人群包文件失败");
        } finally {
            // 删除临时文件
            if (tempFile != null && tempFile.exists()) {
                tempFile.delete();
            }
        }
    }

    @Override
    public BaseResponse<CrowdBagDTO> create(CrowdBagCreateRequest crowdBagCreateRequest,String accountId) {
        log.info("创建人群包");
        String token = vivoAccountInfoPersistService.queryToken(accountId);
        String res = httpInvoke.postJson(this.createUrl(token, accountId), null, JsonUtils.toJson(crowdBagCreateRequest));
        BaseResponse<CrowdBagDTO> obj = JsonUtils.toObj(res, new TypeReference<BaseResponse<CrowdBagDTO>>() {
        });
        if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
            throw new RxDataException(RespStatusEnum.FAILURE.getValue(), "创建人群包异常");
        }
        return obj;
    }

    @Override
    public BaseResponse<CrowdBagQueryDTO> query(CrowdBagQueryRequest crowdBagQueryRequest) {
        log.info("查询人群包");
        String token = vivoAccountInfoPersistService.queryToken("");
        String advId = "";
        String res = httpInvoke.postJson(this.queryUrl(token, advId), null, JsonUtils.toJson(crowdBagQueryRequest));
        BaseResponse<CrowdBagQueryDTO> obj = JsonUtils.toObj(res, new TypeReference<BaseResponse<CrowdBagQueryDTO>>() {
        });
        if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
            throw new RxDataException(RespStatusEnum.FAILURE.getValue(), "查询人群包异常");
        }
        return null;
    }

    @Override
    public BaseResponse<CrowdBagDTO> update(CrowdBagUpdateRequest crowdBagUpdateRequest) {
        log.info("更新人群包");
        String token = vivoAccountInfoPersistService.queryToken("");
        String advId = "";
        String res = httpInvoke.postJson(this.uploadUrl(token, advId), null, JsonUtils.toJson(crowdBagUpdateRequest));
        BaseResponse<CrowdBagDTO> obj = JsonUtils.toObj(res, new TypeReference<BaseResponse<CrowdBagDTO>>() {
        });
        if (ObjectUtils.isEmpty(obj) || obj.getCode() != 0) {
            throw new RxDataException(RespStatusEnum.FAILURE.getValue(), "更新人群包异常");
        }
        return null;
    }

}
