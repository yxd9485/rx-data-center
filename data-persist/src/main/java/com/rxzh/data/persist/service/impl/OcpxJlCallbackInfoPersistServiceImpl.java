package com.rxzh.data.persist.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.rxzh.data.persist.dao.rx.data.mapper.OcpxJlCallbackInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.OcpxJlCallbackInfo;
import com.rxzh.data.persist.service.OcpxJlCallbackInfoPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/12 09:59
 */
@Service("ocpxJlCallbackInfoPersistService")
public class OcpxJlCallbackInfoPersistServiceImpl implements OcpxJlCallbackInfoPersistService {

    @Resource
    private OcpxJlCallbackInfoMapper ocpxJlCallbackInfoMapper;


    @Override
    public int insertSelective(OcpxJlCallbackInfo ocpxJlCallbackInfo) {
        return ocpxJlCallbackInfoMapper.insertSelective(ocpxJlCallbackInfo);
    }
}
