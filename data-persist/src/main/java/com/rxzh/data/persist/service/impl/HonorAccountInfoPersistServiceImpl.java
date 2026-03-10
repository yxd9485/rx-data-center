package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.HonorAccountInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.HonorAccountInfo;
import com.rxzh.data.persist.dao.rx.data.model.HonorAccountInfoExample;
import com.rxzh.data.persist.service.HonorAccountInfoPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/23 19:38
 */
@Service("honorAccountInfoPersistService")
public class HonorAccountInfoPersistServiceImpl implements HonorAccountInfoPersistService {

    @Resource
    private HonorAccountInfoMapper honorAccountInfoMapper;


    @Override
    public int insertSelective(HonorAccountInfo honorAccountInfo) {
        return honorAccountInfoMapper.insertSelective(honorAccountInfo);
    }

    @Override
    public HonorAccountInfo queryByAdvertiserId(String advertiserId) {
        HonorAccountInfoExample honorAccountInfoExample = new HonorAccountInfoExample();
        HonorAccountInfoExample.Criteria criteria = honorAccountInfoExample.createCriteria();
        criteria.andAdvertiserIdEqualTo(advertiserId);
        List<HonorAccountInfo> honorAccountInfos = honorAccountInfoMapper.selectByExample(honorAccountInfoExample);
        if (!CollectionUtils.isEmpty(honorAccountInfos)) {
            return honorAccountInfos.get(0);
        }
        return null;
    }

    @Override
    public int updateByPrimaryKeySelective(HonorAccountInfo record) {
        return honorAccountInfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public List<HonorAccountInfo> queryByParentId(String parentId) {
        HonorAccountInfoExample honorAccountInfoExample = new HonorAccountInfoExample();
        HonorAccountInfoExample.Criteria criteria = honorAccountInfoExample.createCriteria();
        criteria.andParentIdEqualTo(parentId);
        return honorAccountInfoMapper.selectByExample(honorAccountInfoExample);
    }
}
