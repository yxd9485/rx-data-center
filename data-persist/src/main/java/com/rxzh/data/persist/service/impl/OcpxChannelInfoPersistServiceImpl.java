package com.rxzh.data.persist.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.rxzh.data.persist.dao.rx.data.mapper.OcpxChannelInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.OcpxChannelInfo;
import com.rxzh.data.persist.service.OcpxChannelInfoPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/7 17:01
 */
@Service("ocpxChannelInfoPersistService")
public class OcpxChannelInfoPersistServiceImpl implements OcpxChannelInfoPersistService {

    @Resource
    private OcpxChannelInfoMapper ocpxChannelInfoMapper;


    @Override
    public int insertSelective(OcpxChannelInfo ocpxChannelInfo) {
        return ocpxChannelInfoMapper.insertSelective(ocpxChannelInfo);
    }
}
