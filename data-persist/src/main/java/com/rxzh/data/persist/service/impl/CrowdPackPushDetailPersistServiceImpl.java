package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.CrowdPackPushDetailMapper;
import com.rxzh.data.persist.dao.rx.data.model.CrowdPackPushDetail;
import com.rxzh.data.persist.service.CrowdPackPushDetailPersistService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/11 13:23
 */
@Service("crowdPackPushDetailPersistService")
public class CrowdPackPushDetailPersistServiceImpl implements CrowdPackPushDetailPersistService {

    @Resource
    private CrowdPackPushDetailMapper crowdPackPushDetailMapper;

    @Override
    public int insertSelective(CrowdPackPushDetail record) {
        return crowdPackPushDetailMapper.insertSelective(record);
    }
}
