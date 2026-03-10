package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.AmountInfo;

import java.time.LocalDateTime;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/4 16:14
 */
public interface AmountInfoPersistService {

    int updateByPrimaryKeySelective(AmountInfo record);


    AmountInfo selectByAccountId(LocalDateTime dateStr, String canpip, String accountId);


    AmountInfo selectByAdvertiser(LocalDateTime dateStr, String canpip, String accountId, String advertiserName);


    int insertSelective(AmountInfo record);



}
