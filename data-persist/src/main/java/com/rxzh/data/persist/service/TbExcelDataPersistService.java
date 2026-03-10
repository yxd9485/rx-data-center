package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.MtExcelData;
import com.rxzh.data.persist.dao.rx.data.model.TbExcelData;

import java.util.List;

/**
 * description: 描述<br/>
 *
 */
public interface TbExcelDataPersistService {

    List<TbExcelData> queryByAdIdTimeOne(String adid, String time);
}
