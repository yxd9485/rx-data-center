package com.rxzh.data.manage.service.impl;

import com.alibaba.nacos.shaded.com.google.common.collect.Lists;
import com.rxzh.data.api.crowdpack.CrowdPackService;
import com.rxzh.data.api.vivo.VivoService;
import com.rxzh.data.dto.base.BaseResponse;
import com.rxzh.data.dto.base.CrowdPackRequest;
import com.rxzh.data.dto.dmp.CrowdBagCreateRequest;
import com.rxzh.data.dto.dmp.CrowdBagDTO;
import com.rxzh.data.dto.dmp.CrowdBagUploadRequest;
import com.rxzh.data.manage.enums.CanlPipEnum;
import com.rxzh.data.manage.enums.RespStatusEnum;
import com.rxzh.data.manage.exception.RxDataException;
import com.rxzh.data.persist.dao.rx.data.model.CrowdPackPushDetail;
import com.rxzh.data.persist.dao.rx.data.model.CrowdPkgRecord;
import com.rxzh.data.persist.service.CrowdPackPushDetailPersistService;
import com.rxzh.data.persist.service.CrowdPkgRecordPersistService;
import com.rxzh.data.utils.ObjectValidator;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/6 13:33
 */
@DubboService
@Service
public class CrowdPackServiceImpl implements CrowdPackService {

    @Autowired
    private CrowdPkgRecordPersistService crowdPkgRecordPersistService;

    @Autowired
    private VivoService vivoService;

    @Autowired
    private CrowdPackPushDetailPersistService crowdPackPushDetailPersistService;


    @Override
    public void pushCrowdPack(CrowdPackRequest crowdPackRequest) {
        List<CrowdPkgRecord> crowdPkgRecords = crowdPkgRecordPersistService.queryCrowdPackName(crowdPackRequest.getCrowdPackName());
        if (CollectionUtils.isEmpty(crowdPkgRecords)) {
            return;
        }
        if (!ObjectValidator.allFieldsNotNull(crowdPackRequest)) {
            return;
        }
        // todo 上传文件
        this.buildUpload(crowdPkgRecords,crowdPackRequest);
        // todo 创建人群包
        this.buildCreate(crowdPkgRecords,crowdPackRequest);
        // todo 查询推送状态
    }
    private void buildCreate(List<CrowdPkgRecord> crowdPkgRecords,CrowdPackRequest crowdPackRequest) {
        List<String> fileTags = crowdPkgRecords.stream().map(CrowdPkgRecord::getFileTag).collect(Collectors.toList());
        if (CanlPipEnum.VIVO.getKey().equals(crowdPackRequest.getChannelId())) {
            List<List<String>> partitionedLists = Lists.partition(fileTags, 10);
            for (List<String> list: partitionedLists) {
                this.buildVivoCreate(list,crowdPackRequest);
            }
        }


    }
    private void buildUpload(List<CrowdPkgRecord> crowdPkgRecords,CrowdPackRequest crowdPackRequest) {
        Integer channelId = crowdPackRequest.getChannelId();
        // todo 上传文件
        for (CrowdPkgRecord crowdPkgRecord : crowdPkgRecords) {
            if (CanlPipEnum.VIVO.getKey().equals(channelId)) {
                this.buildVivoUpload(crowdPkgRecord,crowdPackRequest);
            }
        }
    }

    private void buildVivoUpload(CrowdPkgRecord crowdPkgRecord,CrowdPackRequest crowdPackRequest) {
        CrowdBagUploadRequest crowdBagUploadRequest = new CrowdBagUploadRequest();
        crowdBagUploadRequest.setAdvertiserId(crowdPackRequest.getAccountIds().get(0));
        crowdBagUploadRequest.setMd5(crowdPkgRecord.getFileMd5());
        crowdBagUploadRequest.setOssPath(crowdPkgRecord.getFilePath());
        BaseResponse<String> upload = vivoService.upload(crowdBagUploadRequest);
        if (ObjectUtils.isEmpty(upload) || upload.getCode() !=0) {
            throw new RxDataException(RespStatusEnum.VIVO_EXCEPTION.getValue(),"上传vivo文件失败");
        }
        crowdPkgRecord.setFileTag(upload.getData());
        crowdPkgRecordPersistService.updateByPrimaryKeySelective(crowdPkgRecord);
    }

    private void buildVivoCreate(List<String> list,CrowdPackRequest crowdPackRequest) {
        CrowdBagCreateRequest crowdBagCreateRequest = new CrowdBagCreateRequest();
        crowdBagCreateRequest.setMatchType(crowdPackRequest.getDeviceType());
        crowdBagCreateRequest.setCrowdName(crowdPackRequest.getCrowdPackName()+"_"+ UUID.randomUUID().toString().replace("-", ""));
        crowdBagCreateRequest.setDescription(crowdPackRequest.getJobName());
        crowdBagCreateRequest.setFileIds(String.join(",",list));
        crowdBagCreateRequest.setExpireDay(crowdPackRequest.getExpireDay());
        crowdBagCreateRequest.setDataSource(crowdPackRequest.getDataSource());
        BaseResponse<CrowdBagDTO> crowdBagDTOBaseResponse = vivoService.create(crowdBagCreateRequest, crowdPackRequest.getAccountIds().get(0));
        if (ObjectUtils.isEmpty(crowdBagDTOBaseResponse) || crowdBagDTOBaseResponse.getCode() != 0) {
            throw new RxDataException(RespStatusEnum.VIVO_EXCEPTION.getValue(),"vivo创建人群包失败");
        }
        CrowdPackPushDetail crowdPackPushDetail = new CrowdPackPushDetail();
        crowdPackPushDetail.setJobName(crowdPackRequest.getJobName());
        crowdPackPushDetail.setCrowdPackName(crowdPackRequest.getCrowdPackName());
        crowdPackPushDetail.setCrowdName(crowdBagCreateRequest.getCrowdName());
        crowdPackPushDetail.setCrowdId(crowdBagDTOBaseResponse.getData().getCrowdId());
        crowdPackPushDetail.setFileTags(crowdBagCreateRequest.getFileIds());
        crowdPackPushDetailPersistService.insertSelective(crowdPackPushDetail);
    }


}
