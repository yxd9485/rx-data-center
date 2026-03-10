package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.QttAccountInfo;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/11 12:54
 */
public interface QttAccountInfoPersistService {

    int insertSelective(QttAccountInfo qttAccountInfo);

    QttAccountInfo selectByAccountId(Long accountId);

    int updateByPrimaryKeySelective(QttAccountInfo record);

    List<QttAccountInfo> queryByClientId(String clientId);



}
