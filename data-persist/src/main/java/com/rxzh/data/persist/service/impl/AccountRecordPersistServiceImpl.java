package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.AccountRecordMapper;
import com.rxzh.data.persist.dao.rx.data.model.AccountRecord;
import com.rxzh.data.persist.dao.rx.data.model.AccountRecordExample;
import com.rxzh.data.persist.service.AccountRecordPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/28 20:26
 */
@Service("accountRecordPersistService")
public class AccountRecordPersistServiceImpl implements AccountRecordPersistService {

    @Resource
    private AccountRecordMapper accountRecordMapper;


    @Override
    public int insertSelective(AccountRecord record) {
        return accountRecordMapper.insertSelective(record);
    }

    @Override
    public List<AccountRecord> selectByExample(String canPip) {
        AccountRecordExample accountRecordExample = new AccountRecordExample();
        AccountRecordExample.Criteria criteria = accountRecordExample.createCriteria();
        criteria.andCanlPipEqualTo(canPip);
        List<AccountRecord> accountRecords = accountRecordMapper.selectByExample(accountRecordExample);
        if (CollectionUtils.isEmpty(accountRecords)) {
            return null;
        }
        return accountRecords;
    }

    @Override
    public List<AccountRecord> queryByProjectName(String projectName) {
        AccountRecordExample accountRecordExample = new AccountRecordExample();
        AccountRecordExample.Criteria criteria = accountRecordExample.createCriteria();
        criteria.andProjectNameEqualTo(projectName);
        List<AccountRecord> accountRecords = accountRecordMapper.selectByExample(accountRecordExample);
        if (CollectionUtils.isEmpty(accountRecords)) {
            return null;
        }
        return accountRecords;
    }


    @Override
    public int updateByPrimaryKeySelective(AccountRecord record) {
        return accountRecordMapper.updateByPrimaryKeySelective(record);
    }
}
