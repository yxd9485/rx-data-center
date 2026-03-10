package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.OcpxReportInfo;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/10 11:32
 */
public interface OcpxReportInfoPersistService {

    int insertSelective(OcpxReportInfo ocpxReportInfo);
}
