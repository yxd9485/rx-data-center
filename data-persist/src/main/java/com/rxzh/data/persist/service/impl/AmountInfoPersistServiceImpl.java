package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.AmountInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.AmountInfo;
import com.rxzh.data.persist.dao.rx.data.model.AmountInfoExample;
import com.rxzh.data.persist.service.AmountInfoPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/4 16:15
 */
@Service("amountInfoPersistService")
public class AmountInfoPersistServiceImpl implements AmountInfoPersistService {

    @Resource
    private AmountInfoMapper amountInfoMapper;


    @Override
    public int updateByPrimaryKeySelective(AmountInfo record) {
        return amountInfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public AmountInfo selectByAccountId(LocalDateTime dateStr, String canpip, String accountId) {
        AmountInfoExample amountInfoExample = new AmountInfoExample();
        AmountInfoExample.Criteria criteria = amountInfoExample.createCriteria();
        criteria.andStartTimeEqualTo(dateStr);
        criteria.andCanlPipEqualTo(canpip);
        criteria.andAccountNameEqualTo(accountId);
        List<AmountInfo> amountInfos = amountInfoMapper.selectByExample(amountInfoExample);
        if (CollectionUtils.isEmpty(amountInfos)) {
            return null;
        }

        return amountInfos.get(0);
    }

    @Override
    public AmountInfo selectByAdvertiser(LocalDateTime dateStr, String canpip, String accountId, String advertiserName) {
        AmountInfoExample amountInfoExample = new AmountInfoExample();
        AmountInfoExample.Criteria criteria = amountInfoExample.createCriteria();
        criteria.andStartTimeEqualTo(dateStr);
        criteria.andCanlPipEqualTo(canpip);
        criteria.andAccountNameEqualTo(accountId);
        criteria.andAdvertiserNameEqualTo(advertiserName);
        List<AmountInfo> amountInfos = amountInfoMapper.selectByExample(amountInfoExample);
        if (CollectionUtils.isEmpty(amountInfos)) {
            return null;
        }
        return amountInfos.get(0);
    }

    @Override
    public int insertSelective(AmountInfo record) {
        return amountInfoMapper.insertSelective(record);
    }
}
