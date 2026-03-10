package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.OcpxChannelInfo;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/7 17:01
 */
public interface OcpxChannelInfoPersistService {

    int insertSelective(OcpxChannelInfo ocpxChannelInfo);
}
