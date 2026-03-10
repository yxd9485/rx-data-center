package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.ThirdTokenConfigMapper;
import com.rxzh.data.persist.dao.rx.data.model.ThirdTokenConfig;
import com.rxzh.data.persist.dao.rx.data.model.ThirdTokenConfigExample;
import com.rxzh.data.persist.service.ThirdTokenConfigPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/11 10:00
 */
@Service("thirdTokenConfigPersistService")
public class ThirdTokenConfigPersistServiceImpl implements ThirdTokenConfigPersistService {

    @Resource
    private ThirdTokenConfigMapper thirdTokenConfigMapper;

    @Override
    public int insertSelective(ThirdTokenConfig thirdTokenConfig) {
        return thirdTokenConfigMapper.insertSelective(thirdTokenConfig);
    }

    @Override
    public int updateByPrimaryKeySelective(ThirdTokenConfig thirdTokenConfig) {
        return thirdTokenConfigMapper.updateByPrimaryKeySelective(thirdTokenConfig);
    }

    @Override
    public ThirdTokenConfig selectByPrimaryKey(Integer id) {
        return thirdTokenConfigMapper.selectByPrimaryKey(id);
    }

    @Override
    public List<ThirdTokenConfig> selectByExample(String canlPip) {
        ThirdTokenConfigExample thirdTokenConfigExample = new ThirdTokenConfigExample();
        ThirdTokenConfigExample.Criteria criteria = thirdTokenConfigExample.createCriteria();
        criteria.andCanlPipEqualTo(canlPip);
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigMapper.selectByExample(thirdTokenConfigExample);
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return null;
        }
        return thirdTokenConfigs;
    }

    @Override
    public ThirdTokenConfig selectByAccount(String canlPip, String uuid) {
        ThirdTokenConfigExample thirdTokenConfigExample = new ThirdTokenConfigExample();
        ThirdTokenConfigExample.Criteria criteria = thirdTokenConfigExample.createCriteria();
        criteria.andCanlPipEqualTo(canlPip);
        criteria.andAccountRoleEqualTo(uuid);
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigMapper.selectByExample(thirdTokenConfigExample);
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return null;
        }
        return thirdTokenConfigs.get(0);
    }

    @Override
    public ThirdTokenConfig selectByAccountId(String canlPip, String accountId) {
        ThirdTokenConfigExample thirdTokenConfigExample = new ThirdTokenConfigExample();
        ThirdTokenConfigExample.Criteria criteria = thirdTokenConfigExample.createCriteria();
        criteria.andCanlPipEqualTo(canlPip);
        criteria.andAccountIdEqualTo(accountId);
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigMapper.selectByExample(thirdTokenConfigExample);
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return null;
        }
        return thirdTokenConfigs.get(0);
    }

    @Override
    public ThirdTokenConfig selectByClientId(String canlPip, String clientId) {
        ThirdTokenConfigExample thirdTokenConfigExample = new ThirdTokenConfigExample();
        ThirdTokenConfigExample.Criteria criteria = thirdTokenConfigExample.createCriteria();
        criteria.andCanlPipEqualTo(canlPip);
        criteria.andClientIdEqualTo(clientId);
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigMapper.selectByExample(thirdTokenConfigExample);
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return null;
        }
        return thirdTokenConfigs.get(0);
    }

    @Override
    public int updateByName(String canlPip, String name,ThirdTokenConfig thirdTokenConfig) {
        ThirdTokenConfigExample thirdTokenConfigExample = new ThirdTokenConfigExample();
        ThirdTokenConfigExample.Criteria criteria = thirdTokenConfigExample.createCriteria();
        criteria.andCanlPipEqualTo(canlPip);
        criteria.andAccountIdEqualTo(name);
        return thirdTokenConfigMapper.updateByExampleSelective(thirdTokenConfig, thirdTokenConfigExample);
    }
}
