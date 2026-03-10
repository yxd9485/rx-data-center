package com.rxzh.data.persist.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.rxzh.data.persist.dao.rx.data.mapper.JlAccountInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.JlAccountInfo;
import com.rxzh.data.persist.dao.rx.data.model.JlAccountInfoExample;
import com.rxzh.data.persist.service.JlAccountInfoPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/24 18:54
 */
@Service("jlAccountInfoPersistService")
public class JlAccountInfoPersistServiceImpl implements JlAccountInfoPersistService {

    @Resource
    private JlAccountInfoMapper jlAccountInfoMapper;

    @Override
    public int insertSelective(JlAccountInfo record) {
        return jlAccountInfoMapper.insertSelective(record);
    }

    @Override
    public JlAccountInfo queryByPa(String parentId, Long accId, Long advId) {
        JlAccountInfoExample jlAccountInfoExample = new JlAccountInfoExample();
        JlAccountInfoExample.Criteria criteria = jlAccountInfoExample.createCriteria();
        criteria.andParentIdEqualTo(parentId);
        criteria.andGztIdEqualTo(accId);
        criteria.andAdvertiserIdEqualTo(advId);
        List<JlAccountInfo> jlAccountInfos = jlAccountInfoMapper.selectByExample(jlAccountInfoExample);
        if (!CollectionUtils.isEmpty(jlAccountInfos)) {
            return jlAccountInfos.get(0);
        }
        return null;
    }

    @Override
    public List<JlAccountInfo> queryByParentId(String parentId) {
        JlAccountInfoExample jlAccountInfoExample = new JlAccountInfoExample();
        JlAccountInfoExample.Criteria criteria = jlAccountInfoExample.createCriteria();
        criteria.andParentIdEqualTo(parentId);
        return jlAccountInfoMapper.selectByExample(jlAccountInfoExample);
    }

    @Override
    public int updateByPrimaryKeySelective(JlAccountInfo record) {
        return jlAccountInfoMapper.updateByPrimaryKeySelective(record);
    }
}
