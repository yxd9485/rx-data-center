package com.rxzh.data.persist.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.rxzh.data.persist.dao.rx.data.mapper.VivoSecondfinanceLogMapper;
import com.rxzh.data.persist.dao.rx.data.model.VivoSecondfinanceLog;
import com.rxzh.data.persist.service.VivoSecondfinanceLogPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/21 17:58
 */
@Service("vivoSecondfinanceLogPersistService")
public class VivoSecondfinanceLogPersistServiceImpl implements VivoSecondfinanceLogPersistService {

    @Resource
    private VivoSecondfinanceLogMapper vivoSecondfinanceLogMapper;

    @Override
    public int insertSelective(VivoSecondfinanceLog record) {
        return vivoSecondfinanceLogMapper.insertSelective(record);
    }
}
