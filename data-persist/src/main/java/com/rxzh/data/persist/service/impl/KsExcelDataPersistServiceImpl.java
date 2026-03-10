package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.KsExcelDataMapper;
import com.rxzh.data.persist.dao.rx.data.model.KsExcelData;
import com.rxzh.data.persist.dao.rx.data.model.KsExcelDataExample;
import com.rxzh.data.persist.service.KsExcelDataPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/14 18:14
 */
@Service("ksExcelDataPersistService")
public class KsExcelDataPersistServiceImpl implements KsExcelDataPersistService {

    @Resource
    private KsExcelDataMapper ksExcelDataMapper;


    @Override
    public List<KsExcelData> queryByChannel(String channelId,String time1,String time2) {
        KsExcelDataExample ksExcelDataExample = new KsExcelDataExample();
        KsExcelDataExample.Criteria criteria = ksExcelDataExample.createCriteria();
        criteria.andCreateDateBetween(time1,time2);
        criteria.andChannelIdEqualTo(channelId);
        return ksExcelDataMapper.selectByExample(ksExcelDataExample);
    }

    @Override
    public KsExcelData queryByChannelId(String channelId, String time) {
        KsExcelDataExample ksExcelDataExample = new KsExcelDataExample();
        KsExcelDataExample.Criteria criteria = ksExcelDataExample.createCriteria();
        criteria.andCreateDateEqualTo(time);
        criteria.andChannelIdEqualTo(channelId);
        List<KsExcelData> ksExcelDatas = ksExcelDataMapper.selectByExample(ksExcelDataExample);
        if (CollectionUtils.isEmpty(ksExcelDatas)) {
            return null;
        }
        return ksExcelDatas.get(0);
    }
}
