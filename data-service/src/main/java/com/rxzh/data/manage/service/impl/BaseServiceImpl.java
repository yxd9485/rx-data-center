package com.rxzh.data.manage.service.impl;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.rxzh.data.api.base.BaseService;
import com.rxzh.data.api.gudiantong.GdtDataService;
import com.rxzh.data.api.juliang.JuliangService;
import com.rxzh.data.api.kuaishou.KuaiShouService;
import com.rxzh.data.api.qutoutiao.QutoutiaoDataService;
import com.rxzh.data.api.vivo.VivoService;
import com.rxzh.data.manage.enums.DateEnum;
import com.rxzh.data.persist.config.RxDataConfiguration;
import com.rxzh.data.persist.dao.rx.data.model.AmountInfo;
import com.rxzh.data.persist.dao.rx.data.model.AmountTransformConversion;
import com.rxzh.data.persist.service.AmountInfoPersistService;
import com.rxzh.data.persist.service.AmountTransformConversionPersistService;
import com.rxzh.data.utils.DateUtils;
import com.rxzh.data.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.*;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/19 17:17
 */
@Service
@Slf4j
@DubboService
public class BaseServiceImpl implements BaseService {

    @Autowired
    private GdtDataService gdtDataService;

    @Autowired
    private JuliangService juliangService;

    @Autowired
    private KuaiShouService kuaiShouService;

    @Autowired
    private QutoutiaoDataService qutoutiaoDataService;

    @Autowired
    private VivoService vivoService;

    @Autowired
    private AmountInfoPersistService amountInfoPersistService;

    @Autowired
    private AmountTransformConversionPersistService amountTransformConversionPersistService;

    @Override
    public void mediaStatistics() {
        log.info("查询实时媒体数据");
        // 线程池配置
        ThreadFactory namedThreadFactory = new ThreadFactoryBuilder().setNameFormat("rx-data-service-%d").build();
        ExecutorService executor = new ThreadPoolExecutor(5, 5, 0L, TimeUnit.MILLISECONDS,
                new LinkedBlockingQueue<>(16), namedThreadFactory, new ThreadPoolExecutor.AbortPolicy());
        CompletionService<String> completionService = new ExecutorCompletionService<>(executor);
        // 提交任务
        completionService.submit(() -> {
            gdtDataService.queryDailyReports(DateEnum.NOW_DAY.name());
            return "Daily reports query completed";
        });
        completionService.submit(() -> {
            juliangService.queryAdvertiserReport(DateEnum.NOW_DAY.name());
            return "Advertiser report query completed";
        });
        completionService.submit(() -> {
            kuaiShouService.queryReport(DateEnum.NOW_DAY.name());
            return "kuaishou report query completed";
        });
        completionService.submit(() -> {
            qutoutiaoDataService.queryReport(DateEnum.NOW_DAY.name());
            return "qutoutiao report query completed";
        });
        completionService.submit(() -> {
            vivoService.callBackReport(DateEnum.NOW_DAY.name());
            return "vivo report query completed";
        });


        // 获取结果
        for (int i = 0; i < 4; i++) {
            try {
                Future<String> future = completionService.take();
                System.out.println(future.get());
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        }
        // 关闭线程池
        executor.shutdown();
    }


    @Override
    @Transactional(transactionManager = RxDataConfiguration.TRAN_MGR_BEAN_NAME, rollbackFor = Exception.class)
    public void amountInfoBuild(AmountInfo amountInfo, List<AmountTransformConversion> amountTransformConversionList) {
       try {
           if (ObjectUtils.isEmpty(amountInfo)) {
               return;
           }
           AmountInfo queryAmountInfo = amountInfoPersistService.selectByAdvertiser(amountInfo.getStartTime(), amountInfo.getCanlPip(), amountInfo.getAccountName(),amountInfo.getAdvertiserName());
           if (ObjectUtils.isEmpty(queryAmountInfo)) {

               amountInfoPersistService.insertSelective(amountInfo);
           } else {
               amountInfo.setId(queryAmountInfo.getId());
               amountInfo.setUpdateTime(DateUtils.localDateNow());
               amountInfoPersistService.updateByPrimaryKeySelective(amountInfo);
           }
           if (Objects.nonNull(amountInfo.getId())){
               //转化事件分组的转化数统计,先删再增
               amountTransformConversionPersistService.deleteByAmountId(amountInfo.getId());
               //todo batch insert
               for (AmountTransformConversion amountTransformConversion : amountTransformConversionList) {
                   amountTransformConversion.setAmountId(amountInfo.getId());
                   amountTransformConversionPersistService.insertSelective(amountTransformConversion);
               }
           }else{
               log.error("amountInfo未设置主键id，mountTransformConversion将不会更新数据" +
                       "，请检查mapper是否有变动，amountInfo:{}", JsonUtils.toJson(amountInfo));
           }

       } catch (Exception e) {
           log.info("数据异常->",e);
       }

    }
}
