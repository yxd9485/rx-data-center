package com.rxzh.data.api.oppo;

import java.time.LocalDate;

public interface OppoService {
    void queryAdReport(LocalDate beginDate, LocalDate endDate);
}
