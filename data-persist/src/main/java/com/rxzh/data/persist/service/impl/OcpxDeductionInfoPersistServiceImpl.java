package com.rxzh.data.persist.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.rxzh.data.persist.dao.rx.data.mapper.OcpxDeductionInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.OcpxDeductionInfo;
import com.rxzh.data.persist.service.OcpxDeductionInfoPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/10 10:57
 */
@Service("ocpxDeductionInfoPersistService")
public class OcpxDeductionInfoPersistServiceImpl implements OcpxDeductionInfoPersistService {

    @Resource
    private OcpxDeductionInfoMapper ocpxDeductionInfoMapper;

    @Override
    public int insertSelective(OcpxDeductionInfo ocpxDeductionInfo) {
        return ocpxDeductionInfoMapper.insertSelective(ocpxDeductionInfo);
    }
}
