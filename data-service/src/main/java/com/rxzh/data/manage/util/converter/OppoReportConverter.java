package com.rxzh.data.manage.util.converter;

import com.rxzh.data.dto.oppo.resp.OppoAdDataQueryItem;
import com.rxzh.data.persist.dao.rx.data.model.OppoAdReportDay;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface OppoReportConverter {
    OppoReportConverter INSTANCE = Mappers.getMapper(OppoReportConverter.class);

    OppoAdReportDay dtoToPo(OppoAdDataQueryItem dto);

    default LocalDate intToLocalDate(Long value) {
        if (value == null) return null;
        return LocalDate.parse(String.valueOf(value), DateTimeFormatter.ofPattern("yyyyMMdd"));
    }
}
