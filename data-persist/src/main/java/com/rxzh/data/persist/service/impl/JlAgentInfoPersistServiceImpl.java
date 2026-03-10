package com.rxzh.data.persist.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.rxzh.data.persist.dao.rx.data.mapper.JlAgentInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.JlAgentInfoExample;
import com.rxzh.data.persist.dao.rx.data.model.JlAgentInfoWithBLOBs;
import com.rxzh.data.persist.service.JlAgentInfoPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/25 11:49
 */
@Service("jlAgentInfoPersistService")
public class JlAgentInfoPersistServiceImpl implements JlAgentInfoPersistService {
    @Resource
    private JlAgentInfoMapper jlAgentInfoMapper;

    @Override
    public int insertSelective(JlAgentInfoWithBLOBs record) {
        return jlAgentInfoMapper.insertSelective(record);
    }

    @Override
    public JlAgentInfoWithBLOBs queryByAgentId(Long advertiserId, Long firstAgentCompanyId,Long firstAgentId) {
        JlAgentInfoExample jlAgentInfoExample = new JlAgentInfoExample();
        JlAgentInfoExample.Criteria criteria = jlAgentInfoExample.createCriteria();
        criteria.andAdvertiserIdEqualTo(advertiserId);
        criteria.andFirstAgentCompanyIdEqualTo(firstAgentCompanyId);
        criteria.andFirstAgentIdEqualTo(firstAgentId);
        List<JlAgentInfoWithBLOBs> jlAgentInfoWithBLOBs = jlAgentInfoMapper.selectByExampleWithBLOBs(jlAgentInfoExample);
        if (!CollectionUtils.isEmpty(jlAgentInfoWithBLOBs)) {
            return jlAgentInfoWithBLOBs.get(0);
        }
        return null;
    }

    @Override
    public int updateByPrimaryKeySelective(JlAgentInfoWithBLOBs record) {
        return jlAgentInfoMapper.updateByPrimaryKeySelective(record);
    }

}
