package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.HonorReportMapper;
import com.rxzh.data.persist.dao.rx.data.model.HonorReport;
import com.rxzh.data.persist.dao.rx.data.model.HonorReportExample;
import com.rxzh.data.persist.service.HonorReportPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/24 21:09
 */
@Service
public class HonorReportPersistServiceImpl implements HonorReportPersistService {

    @Resource
    private HonorReportMapper honorReportMapper;


    @Override
    public int insertSelective(HonorReport record) {
        return honorReportMapper.insertSelective(record);
    }

    @Override
    public HonorReport queryByTimeAndId(String staticTime, String advertiserId) {
        HonorReportExample honorReportExample = new HonorReportExample();
        HonorReportExample.Criteria criteria = honorReportExample.createCriteria();
        criteria.andStaticTimeEqualTo(staticTime);
        criteria.andAdvertiserIdEqualTo(advertiserId);
        List<HonorReport> honorReports = honorReportMapper.selectByExample(honorReportExample);
        if (!CollectionUtils.isEmpty(honorReports)) {
            return honorReports.get(0);
        }
        return null;
    }

    @Override
    public int updateByPrimaryKeySelective(HonorReport record) {
        return honorReportMapper.updateByPrimaryKeySelective(record);
    }
}
