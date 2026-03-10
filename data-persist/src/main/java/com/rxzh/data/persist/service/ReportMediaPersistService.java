package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.ReportMediaAccountDay;

import java.time.LocalDate;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/19 14:25
 */
public interface ReportMediaPersistService {

    int insertSelective(ReportMediaAccountDay record);

    ReportMediaAccountDay selectByTimeChannelAcc(LocalDate time, Integer channelId, String accountId);

    int updateByPrimaryKeySelective(ReportMediaAccountDay record);



}
