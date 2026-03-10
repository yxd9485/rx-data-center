package com.rxzh.data.persist.dao.rx.data.mapper;

import com.rxzh.data.persist.dao.rx.data.model.ChannelOs;
import com.rxzh.data.persist.dao.rx.data.model.SelectedIntDto;
import com.rxzh.data.persist.dao.rx.data.model.TransformTypeMapping;
import com.rxzh.data.persist.dao.rx.data.model.VivoConfigDto;
import com.rxzh.data.persist.vo.AccountProductConversionDTO;
import com.rxzh.data.persist.vo.LinkInfo;
import com.rxzh.data.persist.vo.OcpxReportDto;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CommonMapper {

    List<LinkInfo> getAllLinkInfo();

    List<TransformTypeMapping> getAllTransformMapping();

    List<ChannelOs> getChannelOs();

    List<SelectedIntDto> getChannelCtid();

    VivoConfigDto getVivoAccessToken(@Param("accoutuuid") String accoutuuid);

    OcpxReportDto queryConversion(@Param("accountId") String accountId,@Param("date") String date);

    /**
     * 根据账号id和日期查询账号下每个linkId的转化数
     * 仅包含在平台配置了回传规则的转化事件
     * @param accountId
     * @param date
     * @return
     */
    List<AccountProductConversionDTO> queryProductConversionByAccountAndDate(@Param("accountId") String accountId, @Param("date") String date);
}
