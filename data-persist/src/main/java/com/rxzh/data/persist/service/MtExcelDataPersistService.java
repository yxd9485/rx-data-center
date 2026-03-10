package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.MtExcelData;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/21 15:35
 */
public interface MtExcelDataPersistService {

    List<MtExcelData> queryByChannelIdTime(String channelId,String time1,String time2);

    MtExcelData queryByChannelIdTimeOne(String channelId,String time);
}
