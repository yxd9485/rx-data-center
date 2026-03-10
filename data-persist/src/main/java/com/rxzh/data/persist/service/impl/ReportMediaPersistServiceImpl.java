package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.ReportMediaAccountDayMapper;
import com.rxzh.data.persist.dao.rx.data.model.ReportMediaAccountDay;
import com.rxzh.data.persist.dao.rx.data.model.ReportMediaAccountDayExample;
import com.rxzh.data.persist.service.ReportMediaPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/19 14:25
 */
@Service("reportMediaPersistService")
public class ReportMediaPersistServiceImpl implements ReportMediaPersistService {

    @Resource
    private ReportMediaAccountDayMapper reportMediaAccountDayMapper;


    @Override
    public int insertSelective(ReportMediaAccountDay record) {
        return reportMediaAccountDayMapper.insertSelective(record);
    }

    @Override
    public ReportMediaAccountDay selectByTimeChannelAcc(LocalDate time, Integer channelId, String accountId) {
        ReportMediaAccountDayExample reportMediaAccountDayExample = new ReportMediaAccountDayExample();
        ReportMediaAccountDayExample.Criteria criteria = reportMediaAccountDayExample.createCriteria();
        criteria.andTbDateEqualTo(time);
        criteria.andChannelIdEqualTo(channelId);
        criteria.andAccountIdEqualTo(accountId);
        List<ReportMediaAccountDay> reportMediaAccountDays = reportMediaAccountDayMapper.selectByExample(reportMediaAccountDayExample);
        if (!CollectionUtils.isEmpty(reportMediaAccountDays)) {
            return reportMediaAccountDays.get(0);
        }
        return null;
    }

    @Override
    public int updateByPrimaryKeySelective(ReportMediaAccountDay record) {
        return reportMediaAccountDayMapper.updateByPrimaryKeySelective(record);
    }
}
