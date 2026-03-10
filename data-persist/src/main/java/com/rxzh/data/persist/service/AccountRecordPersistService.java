package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.AccountRecord;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/28 20:26
 */
public interface AccountRecordPersistService {

    int insertSelective(AccountRecord record);

    List<AccountRecord> selectByExample(String canPip);

    List<AccountRecord> queryByProjectName(String projectName);

    int updateByPrimaryKeySelective(AccountRecord record);




}
