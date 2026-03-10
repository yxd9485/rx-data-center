package com.rxzh.data.dto.guangdiantong;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/27 18:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GdtOrganizationAccountRelationReq extends GdtBaseRequest implements Serializable {

    private Integer page;

    private Integer pageSize;

    private String paginationMode;


}
