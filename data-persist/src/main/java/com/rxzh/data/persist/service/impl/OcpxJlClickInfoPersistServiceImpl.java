package com.rxzh.data.persist.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.rxzh.data.persist.dao.rx.data.mapper.OcpxJlClickInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.OcpxJlClickInfo;
import com.rxzh.data.persist.service.OcpxJlClickInfoPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/11 19:06
 */
@Service("ocpxJlClickInfoPersistService")
public class OcpxJlClickInfoPersistServiceImpl implements OcpxJlClickInfoPersistService {

    @Resource
    private OcpxJlClickInfoMapper ocpxJlClickInfoMapper;

    @Override
    public int insertSelective(OcpxJlClickInfo ocpxJlClickInfo) {
        return ocpxJlClickInfoMapper.insertSelective(ocpxJlClickInfo);
    }
}
