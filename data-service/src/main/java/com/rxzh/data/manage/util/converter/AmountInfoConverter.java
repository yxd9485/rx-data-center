package com.rxzh.data.manage.util.converter;

import com.rxzh.data.manage.entity.vo.req.JdTakeoutReq;
import com.rxzh.data.persist.dao.rx.data.model.AmountInfo;
import com.rxzh.data.persist.dao.rx.data.model.AmountTransformConversion;
import com.rxzh.data.persist.dao.rx.data.model.JdTakeout;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Map;

@Mapper
public interface AmountInfoConverter {

    AmountInfoConverter INSTANCE = Mappers.getMapper( AmountInfoConverter.class );

    @Mapping(target = "amountId", source = "id")
    @Mapping(ignore = true, target = "id")
    AmountTransformConversion infoToTransformConversion(AmountInfo amountInfo);

}
