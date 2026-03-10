package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.TbExcelDataMapper;
import com.rxzh.data.persist.dao.rx.data.mapper.WphExcelDataMapper;
import com.rxzh.data.persist.dao.rx.data.model.TbExcelData;
import com.rxzh.data.persist.dao.rx.data.model.TbExcelDataExample;
import com.rxzh.data.persist.dao.rx.data.model.WphExcelData;
import com.rxzh.data.persist.dao.rx.data.model.WphExcelDataExample;
import com.rxzh.data.persist.service.TbExcelDataPersistService;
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
 */
@Service("tbExcelDataPersistService")
public class TbExcelDataPersistServiceImpl implements TbExcelDataPersistService {

    @Resource
    private TbExcelDataMapper tbExcelDataMapper;


    @Override
    public List<TbExcelData> queryByAdIdTimeOne(String adid, String time) {
        TbExcelDataExample example = new TbExcelDataExample();
        example.createCriteria()
                .andAdSlotIdEqualTo(adid)
                .andCreateDateEqualTo(time);
        return tbExcelDataMapper.selectByExample(example);
    }
}
