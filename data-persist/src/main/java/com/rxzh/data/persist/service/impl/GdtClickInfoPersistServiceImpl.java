package com.rxzh.data.persist.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.rxzh.data.persist.dao.rx.data.mapper.GdtClickInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.GdtClickInfoWithBLOBs;
import com.rxzh.data.persist.service.GdtClickInfoPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/14 11:04
 */
@Service("gdtClickInfoPersistService")
public class GdtClickInfoPersistServiceImpl implements GdtClickInfoPersistService {

    @Resource
    private GdtClickInfoMapper gdtClickInfoMapper;


    @Override
    public int insertSelective(GdtClickInfoWithBLOBs gdtClickInfoWithBLOBs) {
        return gdtClickInfoMapper.insertSelective(gdtClickInfoWithBLOBs);
    }
}
