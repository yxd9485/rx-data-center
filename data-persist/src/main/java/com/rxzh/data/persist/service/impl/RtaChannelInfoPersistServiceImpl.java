package com.rxzh.data.persist.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.rxzh.data.persist.dao.rx.data.mapper.RtaChannelInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.RtaChannelInfoWithBLOBs;
import com.rxzh.data.persist.service.RtaChannelInfoPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/1/23 16:56
 */
@Service("rtaChannelInfoPersistService")
public class RtaChannelInfoPersistServiceImpl implements RtaChannelInfoPersistService {

    @Resource
    private RtaChannelInfoMapper rtaChannelInfoMapper;

    @Override
    public int insertSelective(RtaChannelInfoWithBLOBs record) {
        return rtaChannelInfoMapper.insertSelective(record);
    }
}
