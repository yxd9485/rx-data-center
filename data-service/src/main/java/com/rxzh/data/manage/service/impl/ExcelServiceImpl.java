package com.rxzh.data.manage.service.impl;

import com.rxzh.data.api.base.BaseService;
import com.rxzh.data.api.base.ExcelService;
import com.rxzh.data.constant.DateConstant;
import com.rxzh.data.dto.base.BusinessDTO;
import com.rxzh.data.dto.base.ExcelReq;
import com.rxzh.data.manage.async.AsyncConfiguration;
import com.rxzh.data.manage.enums.CanlPipEnum;
import com.rxzh.data.manage.enums.CanlTypeEnum;
import com.rxzh.data.manage.util.converter.AmountInfoConverter;
import com.rxzh.data.persist.dao.rx.data.mapper.CommonMapper;
import com.rxzh.data.persist.dao.rx.data.model.*;
import com.rxzh.data.persist.service.*;
import com.rxzh.data.persist.vo.AccountProductConversionDTO;
import com.rxzh.data.persist.vo.WphExcelDataVo;
import com.rxzh.data.utils.BigDecimalUtil;
import com.rxzh.data.utils.DateUtils;
import com.rxzh.data.utils.JsonUtils;
import com.rxzh.data.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/6 11:45
 */
@Service
@Slf4j
public class ExcelServiceImpl implements ExcelService, ApplicationContextAware, InitializingBean {

    @Autowired
    private BusinessDvertisersPersistService businessDvertisersPersistService;

    @Autowired
    private KsExcelDataPersistService ksExcelDataPersistService;

    @Autowired
    private MtExcelDataPersistService mtExcelDataPersistService;

    @Autowired
    private KsReportPersistService ksReportPersistService;

    @Autowired
    private AccountRecordPersistService accountRecordPersistService;

    @Autowired
    private GdtReportInfoPersistService gdtReportInfoPersistService;

    @Autowired
    private JlGgzRecordPersistService jlGgzRecordPersistService;

    @Autowired
    private VivoAdvEffectPersistService vivoAdvEffectPersistService;

    @Autowired
    private QttReportInfoPersistService qttReportInfoPersistService;

    @Autowired
    private WphExcelDataPersistService wphExcelDataPersistService;

    @Autowired
    private TbExcelDataPersistService tbExcelDataPersistService;

    @Autowired
    private HonorReportPersistService honorReportPersistService;

    @Autowired
    private OppoAdReportDayPersistService oppoAdReportDayPersistService;

    @Autowired
    private CommonMapper commonMapper;


    @Autowired
    private BaseService baseService;

    private ApplicationContext applicationContext;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }

    private ExcelServiceImpl selfProxy;

    @Override
    public void afterPropertiesSet() {
        //如果是代理对象,可以调用代理对象
        this.selfProxy = applicationContext.getBean(this.getClass());
    }


    @Override
    @Async(AsyncConfiguration.ASYNC_EXEC_NAME)
    public void doExcel(ExcelReq excelReq) {
        if (CanlTypeEnum.KS.name().equals(excelReq.getAdvertiserType())) {
            this.selfProxy.queryProportion(CanlTypeEnum.KS.getValue());
        }
        if (CanlTypeEnum.MT.name().equals(excelReq.getAdvertiserType())) {
            this.selfProxy.queryProportion(CanlTypeEnum.MT.getValue());
        }
        if (CanlTypeEnum.WPH.name().equals(excelReq.getAdvertiserType())) {
            this.selfProxy.queryProportion(CanlTypeEnum.WPH.getValue());
        }
        if (CanlTypeEnum.TB.name().equals(excelReq.getAdvertiserType())) {
            this.selfProxy.queryProportion(CanlTypeEnum.TB.getValue());
        }
    }

    @Override
    public void queryProportion(String advType) {
        log.info("查询占比率");
        String startTime = null;
        if (CanlTypeEnum.KS.getValue().equals(advType)) {
            startTime = DateUtils.getPreviousDateStr(10, DateConstant.NORM_DATE_PATTERN);

        } else if (CanlTypeEnum.TB.getValue().equals(advType)) {
            startTime = DateUtils.getPreviousDateStr(5, DateConstant.NORM_DATE_PATTERN);

        } else if (CanlTypeEnum.WPH.getValue().equals(advType)) {
            startTime = DateUtils.getPreviousDateStr(7, DateConstant.NORM_DATE_PATTERN);
        } else {
            startTime = DateUtils.getPreviousDateStr(1, DateConstant.NORM_DATE_PATTERN);
        }
        String endTime = DateUtils.getPreviousDateStr(1, DateConstant.NORM_DATE_PATTERN);
        queryAdvProportion(advType, startTime, endTime);
    }

    @Override
    public void queryAdvProportion(String advType, String startTime, String endTime) {
        List<BusinessDvertisersConfig> businessDvertisersConfigs = businessDvertisersPersistService.queryAdvertiserJc(advType);
        Set<String> jobNames = businessDvertisersConfigs.stream().map(BusinessDvertisersConfig::getJobName).collect(Collectors.toSet());
        for (String jobName : jobNames) {
            List<AccountRecord> accountRecords = accountRecordPersistService.queryByProjectName(jobName);
            if (CollectionUtils.isEmpty(accountRecords)) {
                continue;
            }
            for (AccountRecord accountRecord : accountRecords) {
                AmountInfo amountInfo = new AmountInfo();
                amountInfo.setAccountName(accountRecord.getAccountId());
                amountInfo.setAdid(accountRecord.getAdid());
                amountInfo.setCanlPip(accountRecord.getCanlPip());
                amountInfo.setAdvertiserName(advType);
                amountInfo.setAdvertiserJob(accountRecord.getProjectName());
                amountInfo.setAgentName(accountRecord.getAgentName());
                BusinessDTO businessDTO = new BusinessDTO();
                List<String> datesInRanges = DateUtils.getDatesInRange(startTime, endTime);
                for (String time : datesInRanges) {
                    amountInfo.setStartTime(DateUtils.tranDateTime(time + " 00:00:00", DateConstant.NORM_DATETIME_PATTERN));
                    this.selfProxy.queryMeiTi(businessDTO, accountRecord.getCanlPip(), time, accountRecord.getAccountId(), amountInfo);
                    //当前日期当前账号下每个广告主转化事件对应的转化数的对象的集合
                    List<AmountTransformConversion> amountTransformConversionList = new ArrayList<>();
                    //这个方法必须在amountInfo设置账号属性之后，否则转化数表会没有账号属性
                    this.selfProxy.buildMediaCompAmount(amountInfo, time, amountTransformConversionList);
                    if (CanlTypeEnum.KS.getValue().equals(advType)) {
                        KsExcelData ksExcelData = ksExcelDataPersistService.queryByChannelId(accountRecord.getChannelId(), time);
                        this.selfProxy.buildKsData(ksExcelData, amountInfo, businessDTO, time);
                    }
                    if (CanlTypeEnum.MT.getValue().equals(advType)) {
                        MtExcelData mtExcelData = mtExcelDataPersistService.queryByChannelIdTimeOne(accountRecord.getChannelId(), time);
                        this.selfProxy.buildMtData(mtExcelData, amountInfo);
                    }
                    if (CanlTypeEnum.WPH.getValue().equals(advType)) {
                        WphExcelDataVo wphExcelDataVo = wphExcelDataPersistService.queryByCustomerCount(time, accountRecord.getAccountId());
                        if (ObjectUtils.isEmpty(wphExcelDataVo)) {
                            this.selfProxy.buildWphData(0, amountInfo);
                        } else {
                            this.selfProxy.buildWphData(wphExcelDataVo.getCustomerCount(), amountInfo);
                        }
                    }
                    if (CanlTypeEnum.TB.getValue().equals(advType)) {
                        List<TbExcelData> tbExcelData = tbExcelDataPersistService
                                .queryByAdIdTimeOne(accountRecord.getAdid(), time.replace("-", ""));
                        this.selfProxy.buildTbData(mergeTbExcelData(tbExcelData), amountInfo);
                    }
                    baseService.amountInfoBuild(amountInfo, amountTransformConversionList);
                }
            }

        }
    }

    /**
     * 合并多个 TbExcelData 对象的数据。
     * 如果列表为空，则返回一个所有值均为 "0" 的新对象。
     * 如果列表包含多个对象，将累加各对象的 totalQuantity、targetQuantity 和 estimatedCommission。
     *
     * @param tbExcelData 包含待合并数据的 List，对象为空或列表为空时返回默认对象
     * @return 返回合并后的 TbExcelData 对象
     */
    private static TbExcelData mergeTbExcelData(List<TbExcelData> tbExcelData) {
        TbExcelData mergedData;
        if (!CollectionUtils.isEmpty(tbExcelData)) {
            //合并数据
            mergedData = tbExcelData.get(0);
            if (tbExcelData.size() > 1) {
                for (int i = 1; i < tbExcelData.size(); i++) {
                    TbExcelData curData = tbExcelData.get(i);
                    mergedData.setTotalQuantity(sum(mergedData.getTotalQuantity(), curData.getTotalQuantity()));
                    mergedData.setTargetQuantity(sum(mergedData.getTargetQuantity(), curData.getTargetQuantity()));
                    mergedData.setEstimatedCommission(sum(mergedData.getEstimatedCommission(), curData.getEstimatedCommission()));
                }
            }
        } else {
            mergedData = new TbExcelData();
            mergedData.setEstimatedCommission("0");
            mergedData.setTotalQuantity("0");
            mergedData.setTargetQuantity("0");
        }
        return mergedData;
    }

    /**
     * 计算两个字符串形式的数字之和。
     *
     * @param a 第一个数字字符串，如果为 null 或非数字字符串，将视为 "0"
     * @param b 第二个数字字符串，如果为 null 或非数字字符串，将视为 "0"
     * @return 返回两个数字之和的字符串形式；如果输入无效，则返回 "0"
     */
    private static String sum(String a, String b) {
        try {
            BigDecimal valA = new BigDecimal(Optional.ofNullable(a).orElse("0"));
            BigDecimal valB = new BigDecimal(Optional.ofNullable(b).orElse("0"));
            return valA.add(valB).toPlainString();
        } catch (NumberFormatException e) {
            return "0";
        }
    }

    /**
     * 唯品会利润
     */
    private void buildWphData(Integer newCustomers, AmountInfo amountInfo) {
        if (0 == newCustomers) {
            amountInfo.setTplus1Revenue(new BigDecimal(0));
        }
        if (1 <= newCustomers && newCustomers < 20) {
            amountInfo.setTplus1Revenue(BigDecimalUtil.multiply(new BigDecimal(150), new BigDecimal(newCustomers)));
        }
        if (20 <= newCustomers && newCustomers < 50) {
            amountInfo.setTplus1Revenue(BigDecimalUtil.multiply(new BigDecimal(155), new BigDecimal(newCustomers)));
        }
        if (50 <= newCustomers && newCustomers < 150) {
            amountInfo.setTplus1Revenue(BigDecimalUtil.multiply(new BigDecimal(175), new BigDecimal(newCustomers)));
        }
        if (150 <= newCustomers && newCustomers < 300) {
            amountInfo.setTplus1Revenue(BigDecimalUtil.multiply(new BigDecimal(185), new BigDecimal(newCustomers)));
        }
        if (300 <= newCustomers) {
            amountInfo.setTplus1Revenue(BigDecimalUtil.multiply(new BigDecimal(195), new BigDecimal(newCustomers)));
        }
        amountInfo.setTplus1Profit(BigDecimalUtil.subtract(amountInfo.getTplus1Revenue(), amountInfo.getConsumptionAmount()));

    }


    /**
     * 转化成本
     *
     * @param amountInfo
     * @param amountTransformConversionList
     */
    private void buildMediaCompAmount(AmountInfo amountInfo, String time, List<AmountTransformConversion> amountTransformConversionList) {
        //
        List<AccountProductConversionDTO> accountProductConversionDTOList = commonMapper.queryProductConversionByAccountAndDate(amountInfo.getAccountName(), time);
        if (CollectionUtils.isEmpty(accountProductConversionDTOList)) {
            amountInfo.setConversionCost(new BigDecimal(0));
            amountInfo.setConversionCount(0);
            AmountTransformConversion amountTransformConversion = AmountInfoConverter.INSTANCE.infoToTransformConversion(amountInfo);
            amountTransformConversionList.add(amountTransformConversion);
            return;
        }
        Map<String, AmountTransformConversion> tmpForMerge = new HashMap<>(accountProductConversionDTOList.size());
        //根据转化事件生成对应的AmountTransformConversion
        int totalAccountConversion = 0;
        for (AccountProductConversionDTO accountProductConversionDTO : accountProductConversionDTOList) {
            totalAccountConversion+= accountProductConversionDTO.getConversion();
            tmpForMerge.compute(accountProductConversionDTO.getProductTransformValue(), (transformValue, po) -> {
                if (po == null) {
                    po = AmountInfoConverter.INSTANCE.infoToTransformConversion(amountInfo);
                    po.setProductTransformValue(accountProductConversionDTO.getProductTransformValue());
                    po.setProductTransformName(accountProductConversionDTO.getProductTransformName());
                    po.setConversionCount(accountProductConversionDTO.getConversion());
                    amountTransformConversionList.add(po);
                } else {
                    po.setConversionCount(po.getConversionCount() + accountProductConversionDTO.getConversion());
                }
                return po;
            });
        }
        if (totalAccountConversion == 0L) {
            amountInfo.setConversionCost(new BigDecimal(0));
            amountInfo.setConversionCount(0);
            AmountTransformConversion amountTransformConversion = AmountInfoConverter.INSTANCE.infoToTransformConversion(amountInfo);
            amountTransformConversionList.add(amountTransformConversion);
            return;
        }
        BigDecimal divide = BigDecimalUtil.divide(amountInfo.getConsumptionAmount(), new BigDecimal(totalAccountConversion));
        amountInfo.setConversionCount(totalAccountConversion);
        amountInfo.setConversionCost(divide);
    }

    private void buildMtData(MtExcelData mtExcelData, AmountInfo amountInfo) {
        if (ObjectUtils.isEmpty(mtExcelData) || StringUtils.isBlank(mtExcelData.getDauAmount())) {
            amountInfo.setTplus1Revenue(new BigDecimal(0));
        } else {
            amountInfo.setTplus1Revenue(new BigDecimal(mtExcelData.getDauAmount()));
        }
        amountInfo.setTplus1Profit(BigDecimalUtil.subtract(amountInfo.getTplus1Revenue(), amountInfo.getConsumptionAmount()));
    }

    /**
     * 淘宝利润
     *
     * @param tbExcelData
     * @param amountInfo
     */
    private void buildTbData(TbExcelData tbExcelData, AmountInfo amountInfo) {
        if (ObjectUtils.isEmpty(tbExcelData) || StringUtils.isBlank(tbExcelData.getEstimatedCommission())) {
            amountInfo.setTplus1Revenue(new BigDecimal(0));
        } else {
            amountInfo.setTplus1Revenue(new BigDecimal(tbExcelData.getEstimatedCommission()));
        }
        amountInfo.setTplus1Profit(BigDecimalUtil.subtract(amountInfo.getTplus1Revenue(), amountInfo.getConsumptionAmount()));
    }


    // 组装快手利润相关
    private void buildKsData(KsExcelData ksExcelData, AmountInfo amountInfo, BusinessDTO businessDTO, String time) {
        if (ObjectUtils.isEmpty(ksExcelData)) {
            amountInfo.setTplus1Revenue(new BigDecimal(0));
            amountInfo.setTplus1Profit(BigDecimalUtil.subtract(new BigDecimal(0), amountInfo.getConsumptionAmount()));
            amountInfo.setTplus8Profit(BigDecimalUtil.subtract(new BigDecimal(0), amountInfo.getConsumptionAmount()));
            return;
        }
        if (StringUtils.isBlank(ksExcelData.getKuaishouNewDevices())) {
            ksExcelData.setKuaishouNewDevices("未产出");
        }
        BigDecimal kuaishouNewDevices = new BigDecimal(0);
        // T+8 收入初始值
        BigDecimal all8 = new BigDecimal(0);
        // todo 新设备数
        if (!"未产出".equals(ksExcelData.getKuaishouNewDevices())) {
            kuaishouNewDevices = new BigDecimal(ksExcelData.getKuaishouNewDevices());
            amountInfo.setNewKuaishouDevicesCount(Integer.parseInt(ksExcelData.getKuaishouNewDevices()));
            // Todo T+1 收入
            if (DateUtils.compareToTime(time) >= 0) {
                amountInfo.setTplus1Revenue(BigDecimalUtil.multiply(kuaishouNewDevices, new BigDecimal(8)));
            } else {
                amountInfo.setTplus1Revenue(BigDecimalUtil.multiply(kuaishouNewDevices, new BigDecimal(9)));
            }
            // Todo T+1 预估成本
            amountInfo.setProfitAmount(BigDecimalUtil.divide(amountInfo.getConsumptionAmount(), kuaishouNewDevices));
            // Todo T+1 利润
            amountInfo.setTplus1Profit(BigDecimalUtil.subtract(amountInfo.getTplus1Revenue(), amountInfo.getConsumptionAmount()));

        } else {
            kuaishouNewDevices = new BigDecimal(0);
            amountInfo.setNewKuaishouDevicesCount(0);
            amountInfo.setTplus1Revenue(new BigDecimal(0));
            amountInfo.setTplus1Profit(BigDecimalUtil.subtract(amountInfo.getTplus1Revenue(), amountInfo.getConsumptionAmount()));
        }
        // todo 实际成本
        if (amountInfo.getNewKuaishouDevicesCount() == 0) {
            amountInfo.setActualCost(amountInfo.getConsumptionAmount());
        } else {
            amountInfo.setActualCost(BigDecimalUtil.divide(amountInfo.getConsumptionAmount(), new BigDecimal(ksExcelData.getKuaishouNewDevices())));
        }
        // todo 快手系新换机设备数 换机占比
        if (!"未产出".equals(ksExcelData.getKuaishouNewReplacementDevices())) {
            amountInfo.setNewlySwappedKuaishouDevicesCount(Integer.parseInt(ksExcelData.getKuaishouNewReplacementDevices()));
            amountInfo.setSwappedDeviceRatio(BigDecimalUtil.divide(new BigDecimal(ksExcelData.getKuaishouNewReplacementDevices()), kuaishouNewDevices));
            // Todo T+3实际成本
            BigDecimal subtract = BigDecimalUtil.subtract(kuaishouNewDevices, new BigDecimal(ksExcelData.getKuaishouNewReplacementDevices()));
            if (BigDecimalUtil.isZero(subtract)) {
                amountInfo.setBalance(new BigDecimal(0));
            } else {
                amountInfo.setBalance(BigDecimalUtil.divide(amountInfo.getConsumptionAmount(), subtract));
            }
        } else {
            amountInfo.setNewlySwappedKuaishouDevicesCount(0);
            amountInfo.setSwappedDeviceRatio(new BigDecimal(0));
        }

        String lt71dKuaishouNewDevices = ksExcelData.getLt71dKuaishouNewDevices();
        if (!"未产出".equals(lt71dKuaishouNewDevices)) {
            amountInfo.setLt71NewKuaishouDevicesVolume(Integer.parseInt(lt71dKuaishouNewDevices));
            amountInfo.setLt71Ratio(BigDecimalUtil.divide(new BigDecimal(lt71dKuaishouNewDevices), kuaishouNewDevices));
            BigDecimal lt71 = new BigDecimal(0);
            if (DateUtils.compareToTime(time) >= 0) {
                lt71 = BigDecimalUtil.multiply(new BigDecimal(lt71dKuaishouNewDevices), new BigDecimal(8));
            } else {
                lt71 = BigDecimalUtil.multiply(new BigDecimal(lt71dKuaishouNewDevices), new BigDecimal(9));
            }
            all8 = BigDecimalUtil.add(all8, lt71);
            amountInfo.setAmountType("1");
        } else {
            amountInfo.setLt71NewKuaishouDevicesVolume(0);
            amountInfo.setLt71Ratio(new BigDecimal(0));
        }

        String lt72dKuaishouNewDevices = ksExcelData.getLt72dKuaishouNewDevices();
        if (!"未产出".equals(lt72dKuaishouNewDevices)) {
            amountInfo.setLt72NewKuaishouDevicesVolume(Integer.parseInt(lt72dKuaishouNewDevices));
            amountInfo.setLt72Ratio(BigDecimalUtil.divide(new BigDecimal(lt72dKuaishouNewDevices), kuaishouNewDevices));
            BigDecimal lt72 = BigDecimalUtil.multiply(new BigDecimal(lt72dKuaishouNewDevices), new BigDecimal(12));
            all8 = BigDecimalUtil.add(all8, lt72);
        } else {
            amountInfo.setLt72NewKuaishouDevicesVolume(0);
            amountInfo.setLt72Ratio(new BigDecimal(0));
        }
        String lt73dKuaishouNewDevices = ksExcelData.getLt73dKuaishouNewDevices();
        if (!"未产出".equals(lt73dKuaishouNewDevices)) {
            amountInfo.setLt73NewKuaishouDevicesVolume(Integer.parseInt(lt73dKuaishouNewDevices));
            amountInfo.setLt73Ratio(BigDecimalUtil.divide(new BigDecimal(lt73dKuaishouNewDevices), kuaishouNewDevices));
            BigDecimal lt73 = new BigDecimal(0);
            if (DateUtils.compareToTime(time) >= 0) {
                lt73 = BigDecimalUtil.multiply(new BigDecimal(lt73dKuaishouNewDevices), new BigDecimal(14));
            } else {
                lt73 = BigDecimalUtil.multiply(new BigDecimal(lt73dKuaishouNewDevices), new BigDecimal(13));
            }
            all8 = BigDecimalUtil.add(all8, lt73);
        } else {
            amountInfo.setLt73NewKuaishouDevicesVolume(0);
            amountInfo.setLt73Ratio(new BigDecimal(0));
        }

        String lt74dKuaishouNewDevices = ksExcelData.getLt74dKuaishouNewDevices();
        if (!"未产出".equals(lt74dKuaishouNewDevices)) {
            amountInfo.setLt74NewKuaishouDevicesVolume(Integer.parseInt(lt74dKuaishouNewDevices));
            amountInfo.setLt74Ratio(BigDecimalUtil.divide(new BigDecimal(lt74dKuaishouNewDevices), kuaishouNewDevices));
            BigDecimal lt74 = new BigDecimal(0);
            if (DateUtils.compareToTime(time) >= 0) {
                lt74 = BigDecimalUtil.multiply(new BigDecimal(lt74dKuaishouNewDevices), new BigDecimal(15));
            } else {
                lt74 = BigDecimalUtil.multiply(new BigDecimal(lt74dKuaishouNewDevices), new BigDecimal(14));
            }
            all8 = BigDecimalUtil.add(all8, lt74);
        } else {
            amountInfo.setLt74NewKuaishouDevicesVolume(0);
            amountInfo.setLt74Ratio(new BigDecimal(0));
        }

        String lt75dKuaishouNewDevices = ksExcelData.getLt75dKuaishouNewDevices();
        if (!"未产出".equals(lt75dKuaishouNewDevices)) {
            amountInfo.setLt75NewKuaishouDevicesVolume(Integer.parseInt(lt75dKuaishouNewDevices));
            amountInfo.setLt75Ratio(BigDecimalUtil.divide(new BigDecimal(lt75dKuaishouNewDevices), kuaishouNewDevices));
            BigDecimal lt75 = new BigDecimal(0);
            if (DateUtils.compareToTime(time) >= 0) {
                lt75 = BigDecimalUtil.multiply(new BigDecimal(lt75dKuaishouNewDevices), new BigDecimal(16));
            } else {
                lt75 = BigDecimalUtil.multiply(new BigDecimal(lt75dKuaishouNewDevices), new BigDecimal(15));
            }
            all8 = BigDecimalUtil.add(all8, lt75);
        } else {
            amountInfo.setLt75NewKuaishouDevicesVolume(0);
            amountInfo.setLt75Ratio(new BigDecimal(0));
        }

        String lt76dKuaishouNewDevices = ksExcelData.getLt76dKuaishouNewDevices();
        if (!"未产出".equals(lt76dKuaishouNewDevices)) {
            amountInfo.setLt76NewKuaishouDevicesVolume(Integer.parseInt(lt76dKuaishouNewDevices));
            amountInfo.setLt76Ratio(BigDecimalUtil.divide(new BigDecimal(lt76dKuaishouNewDevices), kuaishouNewDevices));
            BigDecimal lt76 = new BigDecimal(0);
            if (DateUtils.compareToTime(time) >= 0) {
                lt76 = BigDecimalUtil.multiply(new BigDecimal(lt76dKuaishouNewDevices), new BigDecimal(17));
            } else {
                lt76 = BigDecimalUtil.multiply(new BigDecimal(lt76dKuaishouNewDevices), new BigDecimal(16));
            }
            all8 = BigDecimalUtil.add(all8, lt76);
        } else {
            amountInfo.setLt76NewKuaishouDevicesVolume(0);
            amountInfo.setLt76Ratio(new BigDecimal(0));
        }

        String lt77dKuaishouNewDevices = ksExcelData.getLt77dKuaishouNewDevices();
        if (!"未产出".equals(lt77dKuaishouNewDevices)) {
            amountInfo.setLt77NewKuaishouDevicesVolume(Integer.parseInt(lt77dKuaishouNewDevices));
            amountInfo.setLt77Ratio(BigDecimalUtil.divide(new BigDecimal(lt77dKuaishouNewDevices), kuaishouNewDevices));
            BigDecimal lt77 = BigDecimalUtil.multiply(new BigDecimal(lt77dKuaishouNewDevices), new BigDecimal(18));
            all8 = BigDecimalUtil.add(all8, lt77);
        } else {
            amountInfo.setLt77NewKuaishouDevicesVolume(0);
            amountInfo.setLt77Ratio(new BigDecimal(0));
        }
        // todo 快手回流设备数
        if (!"未产出".equals(ksExcelData.getKuaishouReturnDevices())) {
            BigDecimal returnCount = null;
            amountInfo.setReturningKuaishouDevicesCount(Integer.parseInt(ksExcelData.getKuaishouReturnDevices()));
            amountInfo.setReturningDeviceRatio(BigDecimalUtil.divide(new BigDecimal(ksExcelData.getKuaishouReturnDevices()), kuaishouNewDevices));
            if (ksExcelData.getReturnDeviceRetentionRate() == null) {
                returnCount = BigDecimalUtil.multiply(new BigDecimal(ksExcelData.getKuaishouReturnDevices()), new BigDecimal(0));
            } else {
                returnCount = BigDecimalUtil.multiply(new BigDecimal(ksExcelData.getKuaishouReturnDevices()), this.selfProxy.vailBtw(ksExcelData.getReturnDeviceRetentionRate()));
            }
            all8 = BigDecimalUtil.add(all8, returnCount);
        } else {
            amountInfo.setReturningKuaishouDevicesCount(0);
            amountInfo.setReturningDeviceRatio(new BigDecimal(0));
        }
        // todo T+8 收入
        amountInfo.setTplus8Revenue(all8);
        // Todo T+8 利润
        amountInfo.setTplus8Profit(BigDecimalUtil.subtract(amountInfo.getTplus8Revenue(), amountInfo.getConsumptionAmount()));
        // Todo T+8 平均单价
        BigDecimal sub = BigDecimalUtil.subtract(kuaishouNewDevices, new BigDecimal(amountInfo.getNewlySwappedKuaishouDevicesCount()));
        if (BigDecimalUtil.isZero(sub)) {
            amountInfo.setRebates(new BigDecimal(0));
        } else {
            amountInfo.setRebates(BigDecimalUtil.divide(amountInfo.getTplus8Revenue(), sub));
        }
        // Todo 次留率
        if (ObjectUtils.isEmpty(amountInfo.getSecondRetentionCount())) {
            amountInfo.setSecondRetentionCount(0);
        }
        amountInfo.setAccountRetentionRate(BigDecimalUtil.divide(new BigDecimal(amountInfo.getSecondRetentionCount()), kuaishouNewDevices));

        // Todo T+8拉新gap
        if (!"未产出".equals(ksExcelData.getKuaishouNewReplacementDevices())) {
            BigDecimal kuaishouNewReplacementDevices = new BigDecimal(0);
            kuaishouNewReplacementDevices = new BigDecimal(ksExcelData.getKuaishouNewReplacementDevices());
            BigDecimal subtract = BigDecimalUtil.subtract(kuaishouNewDevices, BigDecimalUtil.add(kuaishouNewReplacementDevices, kuaishouNewDevices));
            amountInfo.setEightPullNew(BigDecimalUtil.divide(subtract, kuaishouNewDevices));
        } else {
            amountInfo.setEightPullNew(new BigDecimal(0));
        }

        // todo 激活gpa
        if (!BigDecimalUtil.isZero(kuaishouNewDevices) && !ObjectUtils.isEmpty(businessDTO)) {
            BigDecimal subtract = BigDecimalUtil.subtract(kuaishouNewDevices, new BigDecimal(businessDTO.getActivation()));
            amountInfo.setGap(BigDecimalUtil.divide(subtract, kuaishouNewDevices));
        } else {
            amountInfo.setGap(new BigDecimal(0));
        }
        // todo 次留率gap
        amountInfo.setRetentionGap(this.selfProxy.buildRetentionGap(kuaishouNewDevices, businessDTO));

    }

    private BigDecimal vailBtw(String value) {
        if (BigDecimalUtil.isInRange(value,"0%","10%")) {
            return new BigDecimal(0);
        }
        if (BigDecimalUtil.isInRange(value,"10%","12%")) {
            return new BigDecimal("0.2");
        }
        if (BigDecimalUtil.isInRange(value,"12%","15%")) {
            return new BigDecimal("0.4");
        }
        if (BigDecimalUtil.isInRange(value,"15%","18%")) {
            return new BigDecimal("0.8");
        }
        if (BigDecimalUtil.isInRange(value,"18%","20%")) {
            return new BigDecimal("1");
        }
        return new BigDecimal("1.2");
    }


    private BigDecimal buildRetentionGap(BigDecimal kuaishouNewDevices, BusinessDTO businessDTO) {
        try {
            if (!ObjectUtils.isEmpty(businessDTO) && !BigDecimalUtil.isZero(kuaishouNewDevices)) {
                BigDecimal khcl = BigDecimalUtil.divide(new BigDecimal(businessDTO.getNumberLeft()), kuaishouNewDevices);
                if (!ObjectUtils.isEmpty(khcl) && !BigDecimalUtil.isZero(khcl)) {
                    BigDecimal subtract = BigDecimalUtil.subtract(khcl, businessDTO.getNumberLeftRate());
                    return BigDecimalUtil.divide(subtract, khcl);
                }
            }
        } catch (Exception e) {
            log.info("异常信息->", e);
        }

        return new BigDecimal(0);
    }

    private void queryMeiTi(BusinessDTO businessDTO, String pip, String createDate, String accountId, AmountInfo amountInfo) {
        if (CanlPipEnum.GDT.getValue().equals(pip)) {
            LocalDateTime localDateTime = DateUtils.tranDateTime(createDate + " 00:00:00", DateConstant.NORM_DATETIME_PATTERN);
            GdtReportInfo gdtReportInfo = gdtReportInfoPersistService.queryByDateAndAccountId(localDateTime, Long.parseLong(accountId));
            if (gdtReportInfo != null) {
                businessDTO.setActivation(gdtReportInfo.getConversionsCount());
                businessDTO.setNumberLeft(gdtReportInfo.getRetentionCount());
                businessDTO.setNumberLeftRate(gdtReportInfo.getRetentionRate());
                if (gdtReportInfo.getCost() == null) {
                    amountInfo.setConsumptionAmount(new BigDecimal(0));
                } else {
                    amountInfo.setConsumptionAmount(gdtReportInfo.getCost());
                }
                amountInfo.setExposure(gdtReportInfo.getViewCount());
                amountInfo.setClicks(gdtReportInfo.getValidClickCount());
                amountInfo.setConversionCount(gdtReportInfo.getConversionsCount());
                amountInfo.setSecondRetentionCount(gdtReportInfo.getRetentionCount());
            }
        }
        if (CanlPipEnum.JL.getValue().equals(pip)) {
            JlGgzRecord jlGgzRecord = jlGgzRecordPersistService.selectByExample(createDate + " 00:00:00", Long.parseLong(accountId));
            if (!ObjectUtils.isEmpty(jlGgzRecord)) {
                businessDTO.setActivation(jlGgzRecord.getConvertCount().intValue());
                businessDTO.setNumberLeft(jlGgzRecord.getAttributionNextDayOpenCnt().intValue());
                businessDTO.setNumberLeftRate(jlGgzRecord.getAttributionNextDayOpenRate());
                amountInfo.setConsumptionAmount(jlGgzRecord.getCost());
                amountInfo.setExposure(jlGgzRecord.getShowCount().intValue());
                amountInfo.setClicks(jlGgzRecord.getClick().intValue());
                amountInfo.setConversionCount(jlGgzRecord.getConvertCount().intValue());
                amountInfo.setSecondRetentionCount(jlGgzRecord.getAttributionNextDayOpenRate().intValue());
            }
        }
        if (CanlPipEnum.VIVO.getValue().equals(pip)) {
            String time = DateUtils.tranPatten(createDate, DateConstant.NORM_DATE_PATTERN, DateConstant.PURE_DATE_PATTERN);
            VivoAdvEffect vivoAdvEffect = vivoAdvEffectPersistService.queryByTimeAndAccountId(time, accountId);
            if (!ObjectUtils.isEmpty(vivoAdvEffect)) {
                businessDTO.setActivation(vivoAdvEffect.getActivateCount().intValue());
                businessDTO.setNumberLeft(vivoAdvEffect.getCustomRetainCount().intValue());
                businessDTO.setNumberLeftRate(new BigDecimal(0));
                amountInfo.setConsumptionAmount(vivoAdvEffect.getSpent());
                amountInfo.setExposure(vivoAdvEffect.getShowCount().intValue());
                amountInfo.setClicks(vivoAdvEffect.getClickCount().intValue());
            }
        }
        if (CanlPipEnum.QTT.getValue().equals(pip)) {
            LocalDateTime localDateTime = DateUtils.formatDate(createDate, DateConstant.NORM_DATE_PATTERN);
            QttReportInfo qttReportInfo = qttReportInfoPersistService.queryByAccountId(localDateTime, Long.parseLong(accountId));
            if (!ObjectUtils.isEmpty(qttReportInfo)) {
                businessDTO.setActivation(qttReportInfo.getApiAppActive());
                businessDTO.setNumberLeft(qttReportInfo.getNextDayOpen());
                BigDecimal allConsumptionAmount = BigDecimalUtil.add(qttReportInfo.getCashCost(), qttReportInfo.getCouponCost());
                amountInfo.setConsumptionAmount(allConsumptionAmount);
                amountInfo.setExposure(qttReportInfo.getImpression());
                amountInfo.setClicks(qttReportInfo.getClick());
                businessDTO.setNumberLeftRate(new BigDecimal(0));
            }
        }
        if (CanlPipEnum.KS.getValue().equals(pip)) {
            LocalDateTime localDateTime = DateUtils.formatDate(createDate, DateConstant.NORM_DATE_PATTERN);
            KsReport ksReport = ksReportPersistService.queryByAccountId(localDateTime, Long.parseLong(accountId));
            if (!ObjectUtils.isEmpty(ksReport)) {
                amountInfo.setConsumptionAmount(ksReport.getCharge());
                amountInfo.setExposure(ksReport.getAclick());
                amountInfo.setClicks(ksReport.getBclick());
            } else {
                amountInfo.setConsumptionAmount(new BigDecimal(0));
                amountInfo.setExposure(0);
                amountInfo.setClicks(0);
            }
        }
        if (CanlPipEnum.HONOR.getValue().equals(pip)) {
            HonorReport honorReport = honorReportPersistService.queryByTimeAndId(createDate, accountId);
            if (!ObjectUtils.isEmpty(honorReport)) {
                amountInfo.setConsumptionAmount(honorReport.getAdBilling());
                amountInfo.setClicks(honorReport.getClickCount().intValue());
                amountInfo.setExposure(honorReport.getImpressionCount().intValue());
            }
        }
        if (CanlPipEnum.OPPO.getValue().equalsIgnoreCase(pip)) {
            LocalDate queryDate = LocalDate.parse(createDate, DateTimeFormatter.ofPattern(DateConstant.NORM_DATE_PATTERN));
            OppoAdReportDay oppoAdReportDay = oppoAdReportDayPersistService.queryByFtimeAndOwnerId(queryDate, accountId);
            if (!ObjectUtils.isEmpty(oppoAdReportDay)) {
                amountInfo.setConsumptionAmount(formatStringNumber(oppoAdReportDay.getCost()).divide(new BigDecimal(100), 2, RoundingMode.HALF_UP));
                amountInfo.setClicks(formatStringNumber(oppoAdReportDay.getClick()).intValue());
                amountInfo.setExposure(formatStringNumber(oppoAdReportDay.getExpose()).intValue());
            }
        }
        if (ObjectUtils.isEmpty(amountInfo.getConsumptionAmount()) || BigDecimalUtil.isZero(amountInfo.getConsumptionAmount())) {
            amountInfo.setConsumptionAmount(new BigDecimal(0));
        }
        log.info("插入数据->{}", JsonUtils.toJson(amountInfo));
    }

    /**
         * 格式化字符串为数字
         * @param str 需要格式化的字符串
         * @return 如果输入字符串是数字则返回对应数字字符串，否则返回"0"
         */
        private BigDecimal formatStringNumber(String str) {
            if (StringUtils.isBlank(str)) {
                return BigDecimal.ZERO;
            }
            try {
                return new BigDecimal(str);
            } catch (Exception e) {
                return BigDecimal.ZERO;
            }
        }
}
