package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.GdtAccountInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.GdtAccountInfo;
import com.rxzh.data.persist.dao.rx.data.model.GdtAccountInfoExample;
import com.rxzh.data.persist.service.GdtAccountInfoPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/28 10:44
 */
@Service("gdtAccountInfoPersistService")
public class GdtAccountInfoPersistServiceImpl implements GdtAccountInfoPersistService {

    @Resource
    private GdtAccountInfoMapper gdtAccountInfoMapper;

    @Override
    public int insertSelective(GdtAccountInfo record) {
        return gdtAccountInfoMapper.insertSelective(record);
    }

    @Override
    public GdtAccountInfo selectByAccountId(String parentId, Long accountId) {
        GdtAccountInfoExample gdtAccountInfoExample = new GdtAccountInfoExample();
        GdtAccountInfoExample.Criteria criteria = gdtAccountInfoExample.createCriteria();
        criteria.andParentIdEqualTo(parentId);
        criteria.andAccountIdEqualTo(accountId);
        List<GdtAccountInfo> gdtAccountInfos = gdtAccountInfoMapper.selectByExample(gdtAccountInfoExample);
        if (!CollectionUtils.isEmpty(gdtAccountInfos)) {
            return gdtAccountInfos.get(0);
        }
        return null;
    }

    @Override
    public GdtAccountInfo selectByAccountId(Long accountId) {
        GdtAccountInfoExample gdtAccountInfoExample = new GdtAccountInfoExample();
        GdtAccountInfoExample.Criteria criteria = gdtAccountInfoExample.createCriteria();
        criteria.andAccountIdEqualTo(accountId);
        List<GdtAccountInfo> gdtAccountInfos = gdtAccountInfoMapper.selectByExample(gdtAccountInfoExample);
        if (!CollectionUtils.isEmpty(gdtAccountInfos)) {
            return gdtAccountInfos.get(0);
        }
        return null;
    }

    @Override
    public int updateByPrimaryKeySelective(GdtAccountInfo record) {
        return gdtAccountInfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public List<GdtAccountInfo> queryByParentId(String parentId) {
        GdtAccountInfoExample gdtAccountInfoExample = new GdtAccountInfoExample();
        GdtAccountInfoExample.Criteria criteria = gdtAccountInfoExample.createCriteria();
        criteria.andParentIdEqualTo(parentId);
        List<GdtAccountInfo> gdtAccountInfos = gdtAccountInfoMapper.selectByExample(gdtAccountInfoExample);
        if (CollectionUtils.isEmpty(gdtAccountInfos)) {
            return null;
        }
        return gdtAccountInfos;
    }
}
