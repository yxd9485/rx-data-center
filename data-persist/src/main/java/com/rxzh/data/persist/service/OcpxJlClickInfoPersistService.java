package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.OcpxJlClickInfo;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/11 19:06
 */
public interface OcpxJlClickInfoPersistService {

    int insertSelective(OcpxJlClickInfo ocpxJlClickInfo);
}
