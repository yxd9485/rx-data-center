package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.CrowdPackPushMapper;
import com.rxzh.data.persist.service.CrowdPackPushPersistService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/10 19:07
 */
@Service("crowdPackPushPersistService")
public class CrowdPackPushPersistServiceImpl implements CrowdPackPushPersistService {

    @Resource
    private CrowdPackPushMapper crowdPackPushMapper;





}
