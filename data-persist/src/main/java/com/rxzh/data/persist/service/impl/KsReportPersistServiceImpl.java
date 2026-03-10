package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.KsReportMapper;
import com.rxzh.data.persist.dao.rx.data.model.KsReport;
import com.rxzh.data.persist.dao.rx.data.model.KsReportExample;
import com.rxzh.data.persist.service.KsReportPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/11 13:06
 */
@Service("ksReportPersistService")
public class KsReportPersistServiceImpl implements KsReportPersistService {

    @Resource
    private KsReportMapper ksReportMapper;

    @Override
    public int insertSelective(KsReport record) {
        return ksReportMapper.insertSelective(record);
    }

    @Override
    public int updateByPrimaryKeySelective(KsReport record) {
        return ksReportMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public KsReport queryByAccountId(LocalDateTime time, Long advertiserId) {
        KsReportExample ksReportExample = new KsReportExample();
        KsReportExample.Criteria criteria = ksReportExample.createCriteria();
        criteria.andAdvertiserIdEqualTo(advertiserId);
        criteria.andStatDateEqualTo(time);
        List<KsReport> ksReports = ksReportMapper.selectByExample(ksReportExample);
        if (!CollectionUtils.isEmpty(ksReports)) {
            return ksReports.get(0);
        }
        return null;
    }
}
