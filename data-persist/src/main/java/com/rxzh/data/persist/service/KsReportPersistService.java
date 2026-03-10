package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.KsReport;

import java.time.LocalDateTime;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/11 13:06
 */
public interface KsReportPersistService {

    int insertSelective(KsReport record);

    int updateByPrimaryKeySelective(KsReport record);

    KsReport queryByAccountId(LocalDateTime time, Long advertiserId);


}
