package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.QttReportInfo;

import java.time.LocalDateTime;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/7 16:01
 */
public interface QttReportInfoPersistService {

    int insertSelective(QttReportInfo record);

    QttReportInfo queryByAccountId(LocalDateTime time,Long accountId);

    int updateByPrimaryKeySelective(QttReportInfo record);


}
