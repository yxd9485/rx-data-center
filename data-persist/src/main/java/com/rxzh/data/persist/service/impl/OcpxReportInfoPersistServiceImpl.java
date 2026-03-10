package com.rxzh.data.persist.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.rxzh.data.persist.dao.rx.data.mapper.OcpxReportInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.OcpxReportInfo;
import com.rxzh.data.persist.service.OcpxReportInfoPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/10 11:32
 */
@Service("ocpxReportInfoPersistService")
public class OcpxReportInfoPersistServiceImpl implements OcpxReportInfoPersistService {

    @Resource
    private OcpxReportInfoMapper ocpxReportInfoMapper;

    @Override
    public int insertSelective(OcpxReportInfo ocpxReportInfo) {
        return ocpxReportInfoMapper.insertSelective(ocpxReportInfo);
    }
}
