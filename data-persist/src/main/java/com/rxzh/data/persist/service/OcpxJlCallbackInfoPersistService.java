package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.OcpxJlCallbackInfo;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/12 09:59
 */
public interface OcpxJlCallbackInfoPersistService {

    int insertSelective(OcpxJlCallbackInfo ocpxJlCallbackInfo);
}
