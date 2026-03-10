package com.rxzh.data.persist.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.rxzh.data.persist.dao.rx.data.mapper.JlConfigMapper;
import com.rxzh.data.persist.dao.rx.data.model.JlConfig;
import com.rxzh.data.persist.dao.rx.data.model.JlConfigExample;
import com.rxzh.data.persist.service.JlConfigPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/24 16:41
 */
@Service("jlConfigPersistService")
public class JlConfigPersistServiceImpl implements JlConfigPersistService {

    @Resource
    private JlConfigMapper jlConfigMapper;

    @Override
    public int insertSelective(JlConfig record) {
        return jlConfigMapper.insertSelective(record);
    }

    @Override
    public JlConfig queryAdvertiserId(String parentId,Long advertiserId) {
        JlConfigExample jlConfigExample = new JlConfigExample();
        JlConfigExample.Criteria criteria = jlConfigExample.createCriteria();
        criteria.andParentIdEqualTo(parentId);
        criteria.andAdvertiserIdEqualTo(advertiserId);
        List<JlConfig> jlConfigs = jlConfigMapper.selectByExample(jlConfigExample);
        if (!CollectionUtils.isEmpty(jlConfigs)) {
            return jlConfigs.get(0);
        }
        return null;
    }

    @Override
    public int updateByPrimaryKeySelective(JlConfig record) {
        return jlConfigMapper.updateByPrimaryKeySelective(record);
    }
}
