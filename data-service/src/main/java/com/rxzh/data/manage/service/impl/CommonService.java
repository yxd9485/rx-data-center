package com.rxzh.data.manage.service.impl;

import com.alibaba.fastjson.JSON;
import com.rxzh.data.persist.dao.rx.data.mapper.CommonMapper;
import com.rxzh.data.persist.dao.rx.data.model.ChannelOs;
import com.rxzh.data.persist.dao.rx.data.model.SelectedIntDto;
import com.rxzh.data.persist.dao.rx.data.model.TransformTypeMapping;
import com.rxzh.data.persist.vo.LinkInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class CommonService {

    @Resource
    private CommonMapper configMapper;

    @PostConstruct
    public void init() {
        refreshConfig();
    }

    public static Map<String, LinkInfo> linkInfoMap = new HashMap<>();
    public static Map<Integer, Map<String, String>> channelOsMap = new HashMap<>();
    public static Map<Integer, Map<String, String>> ruleTypeMap = new HashMap<>();
    public static Map<String, Integer> ctidMapper = new HashMap<>();

    @Scheduled(cron = "0 */5 * * * *")
    public void refreshConfig() {
        try {
            // linkinfo
            List<LinkInfo> allLinkInfo = configMapper.getAllLinkInfo();
            linkInfoMap = allLinkInfo.stream().collect(Collectors.toMap(LinkInfo::getLinkId, v -> v));
            log.info("allLinkInfo size: {}, {}", allLinkInfo.size(), JSON.toJSONString(linkInfoMap));
            // os
            List<ChannelOs> channelOsList = configMapper.getChannelOs();
            channelOsMap = channelOsList.stream().collect(Collectors.groupingBy(ChannelOs::getChannelId,
                    Collectors.toMap(ChannelOs::getChannelOsValue, ChannelOs::getOs)));
            // transform rule
            List<TransformTypeMapping> allTransformMapping = configMapper.getAllTransformMapping();
            ruleTypeMap = allTransformMapping.stream().collect(Collectors.groupingBy(TransformTypeMapping::getRuleId,
                    Collectors.toMap(TransformTypeMapping::getProductTransformValue, TransformTypeMapping::getChannelTransformValue)));
            log.info("转化映射：\t" + JSON.toJSONString(ruleTypeMap));
            Map<String, Integer> ctidMapperTemp = configMapper.getChannelCtid().stream().collect(Collectors.toMap(SelectedIntDto::getName,SelectedIntDto::getId));
            ctidMapper = ctidMapperTemp;
            log.info("ctid映射：" + ctidMapper.size());
        } catch (Exception e) {
            log.info("定时拉取异常");
            e.printStackTrace();
        }
    }
}
