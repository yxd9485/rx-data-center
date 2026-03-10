package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.GdtReportInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.GdtReportInfo;
import com.rxzh.data.persist.dao.rx.data.model.GdtReportInfoExample;
import com.rxzh.data.persist.service.GdtReportInfoPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/5 13:07
 */
@Service("gdtReportInfoPersistService")
public class GdtReportInfoPersistServiceImpl implements GdtReportInfoPersistService {
    @Resource
    private GdtReportInfoMapper gdtReportInfoMapper;

    @Override
    public int insertSelective(GdtReportInfo record) {
        return gdtReportInfoMapper.insertSelective(record);
    }

    @Override
    public int updateByPrimaryKeySelective(GdtReportInfo record) {
        return gdtReportInfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public GdtReportInfo queryByDateAndAccountId(LocalDateTime date, Long accountId) {
        GdtReportInfoExample gdtReportInfoExample = new GdtReportInfoExample();
        GdtReportInfoExample.Criteria criteria = gdtReportInfoExample.createCriteria();
        criteria.andCreateDateEqualTo(date);
        criteria.andAccountIdEqualTo(accountId);
        List<GdtReportInfo> gdtReportInfos = gdtReportInfoMapper.selectByExample(gdtReportInfoExample);
        if (CollectionUtils.isEmpty(gdtReportInfos)) {
            return null;
        }
        return gdtReportInfos.get(0);
    }
}
