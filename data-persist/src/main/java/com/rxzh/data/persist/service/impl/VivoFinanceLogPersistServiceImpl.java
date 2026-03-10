package com.rxzh.data.persist.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.rxzh.data.persist.dao.rx.data.mapper.VivoFinanceLogMapper;
import com.rxzh.data.persist.dao.rx.data.model.VivoFinanceLog;
import com.rxzh.data.persist.service.VivoFinanceLogPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/19 11:58
 */
@Service("vivoFinanceLogPersistService")
public class VivoFinanceLogPersistServiceImpl implements VivoFinanceLogPersistService {

    @Resource
    private VivoFinanceLogMapper vivoFinanceLogMapper;

    @Override
    public int insertSelective(VivoFinanceLog record) {
        return vivoFinanceLogMapper.insertSelective(record);
    }
}
