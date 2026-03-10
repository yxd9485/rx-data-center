package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.WphExcelDataMapper;
import com.rxzh.data.persist.dao.rx.data.model.WphExcelData;
import com.rxzh.data.persist.dao.rx.data.model.WphExcelDataExample;
import com.rxzh.data.persist.service.WphExcelDataPersistService;
import com.rxzh.data.persist.vo.WphExcelDataVo;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/9 21:55
 */
@Service("wphExcelDataPersistService")
public class WphExcelDataPersistServiceImpl implements WphExcelDataPersistService {

    @Resource
    private WphExcelDataMapper wphExcelDataMapper;


    @Override
    public Integer queryNewCustomers(String createDate, Set<String> monitorSpotCodes) {
        WphExcelDataExample wphExcelDataExample = new WphExcelDataExample();
        WphExcelDataExample.Criteria criteria = wphExcelDataExample.createCriteria();
        criteria.andCreateDateEqualTo(createDate);
        criteria.andMonitoringSpotCodeIn(new ArrayList<>(monitorSpotCodes));
        List<WphExcelData> wphExcelDatas = wphExcelDataMapper.selectByExample(wphExcelDataExample);
        if (CollectionUtils.isEmpty(wphExcelDatas)) {
            return 0;
        }
        Integer newCustomers = 0;
        for (WphExcelData ws: wphExcelDatas) {
            newCustomers = newCustomers + ws.getNewCustomers();
        }
        return newCustomers;
    }

    @Override
    public WphExcelDataVo queryByCustomerCount(String createDate, String accountId) {
        return wphExcelDataMapper.queryByCustomerCount(createDate, accountId);
    }
}
