package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.GdtClickInfoWithBLOBs;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/14 11:04
 */
public interface GdtClickInfoPersistService {

    int insertSelective(GdtClickInfoWithBLOBs gdtClickInfoWithBLOBs);
}
