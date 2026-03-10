package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.VivoAccountInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.ThirdTokenConfig;
import com.rxzh.data.persist.dao.rx.data.model.VivoAccountInfo;
import com.rxzh.data.persist.dao.rx.data.model.VivoAccountInfoExample;
import com.rxzh.data.persist.dao.rx.data.model.VivoAccountInfoWithBLOBs;
import com.rxzh.data.persist.service.ThirdTokenConfigPersistService;
import com.rxzh.data.persist.service.VivoAccountInfoPersistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/18 10:48
 */
@Service("vivoAccountInfoPersistService")
public class VivoAccountInfoPersistServiceImpl implements VivoAccountInfoPersistService {

    @Resource
    private VivoAccountInfoMapper vivoAccountInfoMapper;

    @Autowired
    private ThirdTokenConfigPersistService thirdTokenConfigPersistService;

    @Override
    public int insertSelective(VivoAccountInfoWithBLOBs record) {
        return vivoAccountInfoMapper.insertSelective(record);
    }

    @Override
    public List<VivoAccountInfo> selectByLevel(Integer level) {
        VivoAccountInfoExample vivoAccountInfoExample = new VivoAccountInfoExample();
        VivoAccountInfoExample.Criteria criteria = vivoAccountInfoExample.createCriteria();
        criteria.andLevelEqualTo(level);
        return vivoAccountInfoMapper.selectByExample(vivoAccountInfoExample);
    }

    @Override
    public int updateByPrimaryKeySelective(VivoAccountInfoWithBLOBs record) {
        return vivoAccountInfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public VivoAccountInfoWithBLOBs queryByUuid(String uuid, Integer level) {
        VivoAccountInfoExample vivoAccountInfoExample = new VivoAccountInfoExample();
        VivoAccountInfoExample.Criteria criteria = vivoAccountInfoExample.createCriteria();
        criteria.andUuidEqualTo(uuid);
        criteria.andLevelEqualTo(level);
        List<VivoAccountInfoWithBLOBs> vivoAccountInfos = vivoAccountInfoMapper.selectByExampleWithBLOBs(vivoAccountInfoExample);
        if (!CollectionUtils.isEmpty(vivoAccountInfos)) {
            return vivoAccountInfos.get(0);
        }
        return null;
    }

    @Override
    public List<VivoAccountInfoWithBLOBs> queryByUuidListAndLevel(List<String> uuidList, Integer level) {
        VivoAccountInfoExample vivoAccountInfoExample = new VivoAccountInfoExample();
        VivoAccountInfoExample.Criteria criteria = vivoAccountInfoExample.createCriteria();
        criteria.andUuidIn(uuidList);
        criteria.andLevelEqualTo(level);
        return vivoAccountInfoMapper.selectByExampleWithBLOBs(vivoAccountInfoExample);
    }

    @Override
    public List<VivoAccountInfoWithBLOBs> queryByParentId(String parentId) {
        VivoAccountInfoExample vivoAccountInfoExample = new VivoAccountInfoExample();
        VivoAccountInfoExample.Criteria criteria = vivoAccountInfoExample.createCriteria();
        criteria.andParentIdEqualTo(parentId);
        List<VivoAccountInfoWithBLOBs> vivoAccountInfos = vivoAccountInfoMapper.selectByExampleWithBLOBs(vivoAccountInfoExample);
        if (!CollectionUtils.isEmpty(vivoAccountInfos)) {
            return vivoAccountInfos;
        }
        return null;
    }

    @Override
    public String queryToken(String uuid) {
        VivoAccountInfoExample vivoAccountInfoExample = new VivoAccountInfoExample();
        VivoAccountInfoExample.Criteria criteria = vivoAccountInfoExample.createCriteria();
        criteria.andUuidEqualTo(uuid);
        List<VivoAccountInfo> vivoAccountInfos = vivoAccountInfoMapper.selectByExample(vivoAccountInfoExample);
        if (!CollectionUtils.isEmpty(vivoAccountInfos)) {
            VivoAccountInfo vivoAccountInfo = vivoAccountInfos.get(0);
            String parentId = vivoAccountInfo.getParentId();
            ThirdTokenConfig thirdTokenConfig = thirdTokenConfigPersistService.selectByAccount("VIVO", parentId);
            return thirdTokenConfig.getAccessToken();
        }
        return null;
    }
}
