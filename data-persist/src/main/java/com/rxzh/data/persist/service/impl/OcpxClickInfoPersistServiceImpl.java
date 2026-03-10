package com.rxzh.data.persist.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rxzh.data.persist.dao.rx.data.mapper.OcpxClickInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.OcpxClickInfoExample;
import com.rxzh.data.persist.dao.rx.data.model.OcpxClickInfoWithBLOBs;
import com.rxzh.data.persist.service.OcpxClickInfoPersistService;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/10 12:48
 */
@Service("ocpxClickInfoPersistService")
public class OcpxClickInfoPersistServiceImpl implements OcpxClickInfoPersistService {

    @Resource
    private OcpxClickInfoMapper ocpxClickInfoMapper;

    @Override
    public int insertSelective(OcpxClickInfoWithBLOBs ocpxClickInfoWithBLOBs) {
        return ocpxClickInfoMapper.insertSelective(ocpxClickInfoWithBLOBs);
    }

    @Override
    public PageInfo<OcpxClickInfoWithBLOBs> getOcpxClickInfo(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        OcpxClickInfoExample ocpxClickInfoExample = new OcpxClickInfoExample();
        OcpxClickInfoExample.Criteria criteria = ocpxClickInfoExample.createCriteria();
        criteria.andJobTypeEqualTo(0);
        List<OcpxClickInfoWithBLOBs> ocpxClickInfoWithBLOBs = ocpxClickInfoMapper.selectByExampleWithBLOBs(ocpxClickInfoExample);
        return new PageInfo<>(ocpxClickInfoWithBLOBs);
    }

    @Override
    public int updateByPrimaryKeySelective(OcpxClickInfoWithBLOBs ocpxClickInfoWithBLOBs) {
        return ocpxClickInfoMapper.updateByPrimaryKeySelective(ocpxClickInfoWithBLOBs);
    }
}
