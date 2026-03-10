package com.rxzh.data.persist.service;

import com.rxzh.data.persist.vo.WphExcelDataVo;

import java.util.Set;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/5/9 21:55
 */
public interface WphExcelDataPersistService {

    Integer queryNewCustomers(String createDate, Set<String> monitorSpotCodes);

    WphExcelDataVo queryByCustomerCount(String createDate,String accountId);
}
