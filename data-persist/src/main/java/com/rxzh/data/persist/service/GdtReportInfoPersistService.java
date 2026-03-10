package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.GdtReportInfo;

import java.time.LocalDateTime;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/5 13:06
 */
public interface GdtReportInfoPersistService {

    int insertSelective(GdtReportInfo record);

    int updateByPrimaryKeySelective(GdtReportInfo record);

    GdtReportInfo queryByDateAndAccountId(LocalDateTime date, Long accountId);


}
