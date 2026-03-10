package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.HonorReport;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/5/24 21:09
 */
public interface HonorReportPersistService {

    int insertSelective(HonorReport record);

    HonorReport queryByTimeAndId(String staticTime,String advertiserId);

    int updateByPrimaryKeySelective(HonorReport record);

}
