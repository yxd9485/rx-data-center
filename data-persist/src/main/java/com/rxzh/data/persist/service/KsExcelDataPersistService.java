package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.KsExcelData;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/14 18:14
 */
public interface KsExcelDataPersistService {

    List<KsExcelData> queryByChannel(String channelId,String time1,String time2);

    KsExcelData queryByChannelId(String channelId,String time);
}
