package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.CrowdPkgRecord;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/6/10 15:04
 */
public interface CrowdPkgRecordPersistService {

    List<CrowdPkgRecord> queryCrowdPackName(String crowdPackName);

    /**
     * 更新CrowdPkgRecord
     * @param crowdPkgRecord
     * @return
     */
    int updateByPrimaryKeySelective(CrowdPkgRecord crowdPkgRecord);
}

