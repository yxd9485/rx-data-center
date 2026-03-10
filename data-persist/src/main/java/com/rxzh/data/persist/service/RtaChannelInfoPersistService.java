package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.RtaChannelInfoWithBLOBs;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/1/23 16:55
 */
public interface RtaChannelInfoPersistService {

    int insertSelective(RtaChannelInfoWithBLOBs record);

}
