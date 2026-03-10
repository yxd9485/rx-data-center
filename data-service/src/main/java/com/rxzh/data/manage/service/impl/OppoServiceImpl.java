package com.rxzh.data.manage.service.impl;

import com.rxzh.data.api.oppo.OppoService;
import com.rxzh.data.dto.oppo.req.OppoAdDataBaseReq;
import com.rxzh.data.dto.oppo.req.OppoAdDataQueryParam;
import com.rxzh.data.dto.oppo.req.OppoApiMetaInfo;
import com.rxzh.data.dto.oppo.resp.OppoAdDataQueryItem;
import com.rxzh.data.dto.oppo.resp.OppoReportPageResp;
import com.rxzh.data.manage.config.NacosConfigConfiguration;
import com.rxzh.data.manage.exception.oppo.OppoApiException;
import com.rxzh.data.manage.util.converter.OppoAccountConverter;
import com.rxzh.data.manage.util.converter.OppoReportConverter;
import com.rxzh.data.manage.util.oppo.OppoUtil;
import com.rxzh.data.persist.dao.rx.data.mapper.OppoAccountInfoMapper;
import com.rxzh.data.persist.dao.rx.data.mapper.ext.OppoAdReportDayExtMapper;
import com.rxzh.data.persist.dao.rx.data.model.OppoAccountInfo;
import com.rxzh.data.persist.dao.rx.data.model.OppoAccountInfoExample;
import com.rxzh.data.persist.dao.rx.data.model.OppoAdReportDay;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * OPPO广告数据服务实现类
 * 该服务主要用于处理OPPO广告平台相关的数据操作，包括：
 * 1. 广告数据的查询和同步
 * 2. 账户信息的管理
 * 3. 广告报表数据的处理
 */
@Service
@Slf4j
@DubboService
public class OppoServiceImpl implements OppoService {

    @Autowired
    private NacosConfigConfiguration nacosConfigConfiguration;

    @Autowired
    private OppoAdReportDayExtMapper oppoAdReportDayExtMapper;

    @Autowired
    private OppoAccountInfoMapper oppoAccountInfoMapper;

    /**
     * 查询广告报表数据
     * 根据指定的时间范围查询广告报表数据，并进行数据的同步和入库操作
     *
     * @param beginDate 开始日期
     * @param endDate   结束日期
     */
    @Override
    public void queryAdReport(LocalDate beginDate, LocalDate endDate) {
        OppoAccountInfoExample example = new OppoAccountInfoExample();
        example.createCriteria()
                .andApiIdIsNotNull()
                .andApiKeyIsNotNull();
        List<OppoAccountInfo> oppoAccountInfoList = oppoAccountInfoMapper.selectByExample(example);
        if (oppoAccountInfoList.isEmpty()) {
            return;
        }
        for (OppoAccountInfo po : oppoAccountInfoList) {
            OppoApiMetaInfo oppoApiMetaInfo = OppoAccountConverter.INSTANCE.poToMetaInfo(po);
            try {
                log.info("账户[{}]开始拉取[{}]到[{}]的广告报表数据", oppoApiMetaInfo.getOwnerId(), beginDate, endDate);
                queryAdData(beginDate, endDate, oppoApiMetaInfo);
                log.info("账户[{}]拉取[{}]到[{}]的广告报表数据结束", oppoApiMetaInfo.getOwnerId(), beginDate, endDate);
            }catch (Exception e){
                log.error("oppo账号[{}]拉取[{}]到[{}]的广告报表时异常", oppoApiMetaInfo.getApiKey(), beginDate, endDate, e);
            }
        }
    }

    /**
     * 查询广告数据
     * 调用OPPO广告API查询广告数据，并将数据进行入库操作
     *
     * @param beginDate     开始日期
     * @param endDate       结束日期
     * @param oppoApiMetaInfo OPPO API元信息
     */
    private void queryAdData(LocalDate beginDate, LocalDate endDate, OppoApiMetaInfo oppoApiMetaInfo) {
        int pageIndex = 1;
        int pageSize = 100;
        int pageCount = 1;
        while (pageIndex <= pageCount) {
            OppoAdDataBaseReq<OppoAdDataQueryParam> req = new OppoAdDataBaseReq<>();
            req.setPage(pageIndex++);
            req.setPageCount(pageSize);
            req.setBeginTime(beginDate);
            req.setEndTime(endDate);
            req.setTimeLevel("DAY");
            OppoAdDataQueryParam oppoAdDataQueryParam = new OppoAdDataQueryParam();
            oppoAdDataQueryParam.setGroupByColumn("owner_id");
            oppoAdDataQueryParam.setFilter_zero(0);
            req.setParaMap(oppoAdDataQueryParam);
            String url = nacosConfigConfiguration.getOppoDomain() + nacosConfigConfiguration.getOppoQueryAdDataPath();
            try {
                OppoReportPageResp<OppoAdDataQueryItem> resp = OppoUtil.doReportPostJson(url, OppoAdDataQueryItem.class, req, oppoApiMetaInfo);
                if (resp != null) {
                    if (CollectionUtils.isNotEmpty(resp.getItems())) {
                        List<OppoAdReportDay> poList =
                                resp.getItems().stream().map(OppoReportConverter.INSTANCE::dtoToPo).collect(Collectors.toList());
                        //入库
                        if (poList.size() < 2){
                            oppoAdReportDayExtMapper.insertOrUpdate(poList.get(0));
                        }else{
                            oppoAdReportDayExtMapper.batchInsertOrUpdate(poList);
                        }
                    }
                    if (Objects.nonNull(resp.getTotalCount())) {
                        pageCount = (resp.getTotalCount() + pageSize - 1) / pageSize;
                    }
                } else {
                    log.error("queryAdData请求api返回结果为空,请求参数:{}", req);
                }

            } catch (OppoApiException e) {
                log.error("queryAdData请求api返回错误 code:[{}] msg:[{}]", e.getCode(), e.getMsg());
            } catch (Exception e) {
                log.error("queryAdData请求api异常: {}", ExceptionUtils.getStackTrace(e));
            }
        }
    }
}
