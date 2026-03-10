package com.rxzh.data.dto.oppo.req;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;

/**
 * 公共请求参数父类
 */
@Data
public class OppoAdDataBaseReq<T> {
    /**
     * 起始时间 不填的话默认是当天如20201001
     * beginTime endTime须配合使用
     */
    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate beginTime;
    /**
     * 结束时间 不填的话默认是当天如20201001
     * beginTime endTime须配合使用
     */
    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate endTime;
    /**
     * 时间聚合粒度，可填值（必须大写）：HOUR（小时），DAY（天），ALL（整体），默认按天粒度，ALL粒度暂不支持查询当日数据
     */
    private String timeLevel;
    /**
     * 分页起始，默认1
     */
    private Integer page;
    /**
     * 分页大小，默认10
     */
    private Integer pageCount;
    /**
     * 排序字段，建议配合ascDesc一起使用，如orderByColumns: "ftime",ascDesc: "DESC"
     */
    private String orderByColumns;
    /**
     * 正序逆序 可取值 ASC DESC两种 不可取其他值 支持大小写，建议配合orderByColumns一起使用
     */
    private String ascDesc;
    /**
     * 与业务相关的具体参数，见paraMap参数说明
     */
    private T paraMap;
}
