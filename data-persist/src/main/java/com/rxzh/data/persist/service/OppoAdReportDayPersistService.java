package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.OppoAdReportDay;

import java.time.LocalDate;

public interface OppoAdReportDayPersistService {
    OppoAdReportDay queryByFtimeAndOwnerId(LocalDate createDate, String accountId);
}
