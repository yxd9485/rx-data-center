package com.rxzh.data.api.base;

import com.rxzh.data.dto.base.ExcelReq;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/6 11:45
 */
public interface ExcelService {

    void doExcel(ExcelReq excelReq);

    void queryProportion(String advType);

    void queryAdvProportion(String advType, String startTime, String endTime);
}
