package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.OppoAdReportDayMapper;
import com.rxzh.data.persist.dao.rx.data.model.OppoAdReportDay;
import com.rxzh.data.persist.dao.rx.data.model.OppoAdReportDayExample;
import com.rxzh.data.persist.service.OppoAdReportDayPersistService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/28 20:26
 */
@Service
public class OppoAdReportDayPersistServiceImpl implements OppoAdReportDayPersistService {

    @Resource
    private OppoAdReportDayMapper oppoAdReportDayMapper;


    @Override
    public OppoAdReportDay queryByFtimeAndOwnerId(LocalDate createDate, String accountId) {
        OppoAdReportDayExample example = new OppoAdReportDayExample();
        example.createCriteria().andFtimeEqualTo(createDate)
                .andOwnerIdEqualTo(accountId);
        List<OppoAdReportDay> oppoAdReportDays = oppoAdReportDayMapper.selectByExample(example);
        if (oppoAdReportDays != null && !oppoAdReportDays.isEmpty()) {
            return oppoAdReportDays.get(0);
        }
        return null;
    }
}
