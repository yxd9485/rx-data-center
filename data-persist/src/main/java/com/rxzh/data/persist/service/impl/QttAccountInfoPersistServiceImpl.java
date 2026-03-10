package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.QttAccountInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.QttAccountInfo;
import com.rxzh.data.persist.dao.rx.data.model.QttAccountInfoExample;
import com.rxzh.data.persist.service.QttAccountInfoPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/11 12:54
 */
@Service("qttAccountInfoPersistService")
public class QttAccountInfoPersistServiceImpl implements QttAccountInfoPersistService {

    @Resource
    private QttAccountInfoMapper qttAccountInfoMapper;

    @Override
    public int insertSelective(QttAccountInfo qttAccountInfo) {
        return qttAccountInfoMapper.insertSelective(qttAccountInfo);
    }

    @Override
    public QttAccountInfo selectByAccountId(Long accountId) {
        QttAccountInfoExample qttAccountInfoExample = new QttAccountInfoExample();
        QttAccountInfoExample.Criteria criteria = qttAccountInfoExample.createCriteria();
        criteria.andAccountIdEqualTo(accountId);
        List<QttAccountInfo> qttAccountInfos = qttAccountInfoMapper.selectByExample(qttAccountInfoExample);
        if (CollectionUtils.isEmpty(qttAccountInfos)) {
            return null;
        }
        return qttAccountInfos.get(0);
    }

    @Override
    public int updateByPrimaryKeySelective(QttAccountInfo record) {
        return qttAccountInfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public List<QttAccountInfo> queryByClientId(String clientId) {
        QttAccountInfoExample qttAccountInfoExample = new QttAccountInfoExample();
        QttAccountInfoExample.Criteria criteria = qttAccountInfoExample.createCriteria();
        criteria.andClientIdEqualTo(clientId);
        return qttAccountInfoMapper.selectByExample(qttAccountInfoExample);
    }
}
