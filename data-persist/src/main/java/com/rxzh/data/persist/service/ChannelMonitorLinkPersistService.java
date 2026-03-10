package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.ChannelMonitorLink;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/5/9 17:31
 */
public interface ChannelMonitorLinkPersistService {

    List<ChannelMonitorLink> queryByAccountId(String accountId);

}
