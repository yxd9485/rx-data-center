package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.KsAccountInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.KsAccountInfo;
import com.rxzh.data.persist.dao.rx.data.model.KsAccountInfoExample;
import com.rxzh.data.persist.service.KsAccountInfoPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/10 19:08
 */
@Service("ksAccountInfoPersistService")
public class KsAccountInfoPersistServiceImpl implements KsAccountInfoPersistService {

    @Resource
    private KsAccountInfoMapper ksAccountInfoMapper;


    @Override
    public int insertSelective(KsAccountInfo record) {
        return ksAccountInfoMapper.insertSelective(record);
    }

    @Override
    public int updateByPrimaryKeySelective(KsAccountInfo record) {
        return ksAccountInfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public KsAccountInfo queryByParAccount(String parentId, Long advertiserId) {
        KsAccountInfoExample ksAccountInfoExample = new KsAccountInfoExample();
        KsAccountInfoExample.Criteria criteria = ksAccountInfoExample.createCriteria();
        criteria.andParentIdEqualTo(parentId);
        criteria.andAdvertiserIdEqualTo(advertiserId);
        List<KsAccountInfo> ksAccountInfos = ksAccountInfoMapper.selectByExample(ksAccountInfoExample);
        if (!CollectionUtils.isEmpty(ksAccountInfos)) {
           return ksAccountInfos.get(0);
        }
        return null;
    }

    @Override
    public List<KsAccountInfo> queryByParentId(String parentId) {
        KsAccountInfoExample ksAccountInfoExample = new KsAccountInfoExample();
        KsAccountInfoExample.Criteria criteria = ksAccountInfoExample.createCriteria();
        criteria.andParentIdEqualTo(parentId);
        return ksAccountInfoMapper.selectByExample(ksAccountInfoExample);
    }
}
