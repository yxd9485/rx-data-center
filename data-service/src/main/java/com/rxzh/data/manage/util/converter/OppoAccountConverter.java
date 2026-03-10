package com.rxzh.data.manage.util.converter;

import com.rxzh.data.dto.oppo.req.OppoApiMetaInfo;
import com.rxzh.data.persist.dao.rx.data.model.OppoAccountInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface OppoAccountConverter {
    OppoAccountConverter INSTANCE = Mappers.getMapper(OppoAccountConverter.class);

    OppoApiMetaInfo poToMetaInfo(OppoAccountInfo po);

}
