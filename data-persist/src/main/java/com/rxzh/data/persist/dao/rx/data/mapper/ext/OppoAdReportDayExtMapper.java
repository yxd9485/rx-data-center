package com.rxzh.data.persist.dao.rx.data.mapper.ext;

import com.rxzh.data.persist.dao.rx.data.model.OppoAdReportDay;

import java.util.List;

public interface OppoAdReportDayExtMapper {
    /**
     * 插入或更新OppoAdReportDay记录。
     * 如果主键存在则更新，否则插入。
     */
    int insertOrUpdate(OppoAdReportDay record);

    /**
     * 批量更新插入OppoAdReportDay记录。
     * @param list
     * @return
     */
    int batchInsertOrUpdate(List<OppoAdReportDay> list);
}

