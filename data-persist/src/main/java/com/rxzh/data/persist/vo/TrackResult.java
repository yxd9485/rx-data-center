package com.rxzh.data.persist.vo;

import lombok.Data;


@Data
public class TrackResult {

    private Integer code;
    private String msg;
    private boolean success;

    public TrackResult() {
    }

    public TrackResult(ApiResultEnum resultEnum) {
        this.code = resultEnum.getCode();
        this.msg = resultEnum.getMsg();
        this.success = resultEnum.getCode().equals(ApiResultEnum.SUCCESS.getCode());
    }

    public void setResult(ApiResultEnum resultEnum) {
        this.code = resultEnum.getCode();
        this.msg = resultEnum.getMsg();
        this.success = resultEnum.getCode().equals(ApiResultEnum.SUCCESS.getCode());
    }
}
