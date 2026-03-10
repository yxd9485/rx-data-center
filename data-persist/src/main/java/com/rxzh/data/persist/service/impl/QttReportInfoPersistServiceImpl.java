package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.QttReportInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.QttReportInfo;
import com.rxzh.data.persist.dao.rx.data.model.QttReportInfoExample;
import com.rxzh.data.persist.service.QttReportInfoPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/7 16:01
 */
@Service("qttReportInfoPersistService")
public class QttReportInfoPersistServiceImpl implements QttReportInfoPersistService {

    @Resource
    private QttReportInfoMapper qttReportInfoMapper;


    @Override
    public int insertSelective(QttReportInfo record) {
        return qttReportInfoMapper.insertSelective(record);
    }

    @Override
    public QttReportInfo queryByAccountId(LocalDateTime time, Long accountId) {
        QttReportInfoExample qttReportInfoExample = new QttReportInfoExample();
        QttReportInfoExample.Criteria criteria = qttReportInfoExample.createCriteria();
        criteria.andAccountIdEqualTo(accountId);
        criteria.andCreateDateEqualTo(time);
        List<QttReportInfo> qttReportInfos = qttReportInfoMapper.selectByExample(qttReportInfoExample);
        if (!CollectionUtils.isEmpty(qttReportInfos)) {
            return qttReportInfos.get(0);
        }
        return null;
    }

    @Override
    public int updateByPrimaryKeySelective(QttReportInfo record) {
        return qttReportInfoMapper.updateByPrimaryKeySelective(record);
    }

}
