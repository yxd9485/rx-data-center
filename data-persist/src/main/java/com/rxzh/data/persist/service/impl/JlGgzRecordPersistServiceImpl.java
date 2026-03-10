package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.JlGgzRecordMapper;
import com.rxzh.data.persist.dao.rx.data.model.JlGgzRecord;
import com.rxzh.data.persist.dao.rx.data.model.JlGgzRecordExample;
import com.rxzh.data.persist.service.JlGgzRecordPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/25 17:33
 */
@Service("jlGgzRecordPersistService")
public class JlGgzRecordPersistServiceImpl implements JlGgzRecordPersistService {

    @Resource
    private JlGgzRecordMapper jlGgzRecordMapper;

    @Override
    public int insertSelective(JlGgzRecord record) {
        return jlGgzRecordMapper.insertSelective(record);
    }

    @Override
    public JlGgzRecord selectByExample(String dayTime, Long advertiserId) {
        JlGgzRecordExample jlGgzRecordExample = new JlGgzRecordExample();
        JlGgzRecordExample.Criteria criteria = jlGgzRecordExample.createCriteria();
        criteria.andDayTimeEqualTo(dayTime);
        criteria.andAdvertiserIdEqualTo(advertiserId);
        List<JlGgzRecord> jlGgzRecords = jlGgzRecordMapper.selectByExample(jlGgzRecordExample);
        if (!CollectionUtils.isEmpty(jlGgzRecords)) {
            return jlGgzRecords.get(0);
        }
        return null;
    }

    @Override
    public int updateByPrimaryKeySelective(JlGgzRecord record) {
        return jlGgzRecordMapper.updateByPrimaryKeySelective(record);
    }
}
