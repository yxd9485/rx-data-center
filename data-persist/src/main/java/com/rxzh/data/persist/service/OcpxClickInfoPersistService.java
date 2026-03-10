package com.rxzh.data.persist.service;

import com.github.pagehelper.PageInfo;
import com.rxzh.data.persist.dao.rx.data.model.OcpxClickInfoWithBLOBs;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/10 12:47
 */
public interface OcpxClickInfoPersistService {

    int insertSelective(OcpxClickInfoWithBLOBs ocpxClickInfoWithBLOBs);


    /**
     * 分页查询补偿数据
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageInfo<OcpxClickInfoWithBLOBs> getOcpxClickInfo(int pageNum, int pageSize);



    int updateByPrimaryKeySelective(OcpxClickInfoWithBLOBs ocpxClickInfoWithBLOBs);








}
