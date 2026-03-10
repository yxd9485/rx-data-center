package com.rxzh.data.manage.mapper.ext;

import com.rxzh.data.persist.dao.rx.data.mapper.OppoAdReportDayMapper;
import com.rxzh.data.persist.dao.rx.data.mapper.ext.OppoAdReportDayExtMapper;
import com.rxzh.data.persist.dao.rx.data.model.OppoAdReportDay;
import com.rxzh.data.persist.dao.rx.data.model.OppoAdReportDayExample;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


//@SpringBootTest
//@ActiveProfiles("dev")
//@Transactional
public class OppoAdReportDayExtMapperTest {

    @Autowired
    private OppoAdReportDayExtMapper extMapper;

    @Autowired
    private OppoAdReportDayMapper mapper;

//    @Test
    public void testInsertOrUpdateAllFields() {
        // 1. 测试插入
        LocalDate ftime = LocalDate.of(2024, 6, 10);
        String ownerId = "owner123";
        OppoAdReportDay record1 = createFullRecord(ftime, ownerId, "1");
        extMapper.insertOrUpdate(record1);

        // 验证插入的记录
        OppoAdReportDay fromDb1 = mapper.selectByPrimaryKey(record1.getId());
        assertThat(record1)
                .isNotNull()
                .usingRecursiveComparison()
                .ignoringFields("createTime", "updateTime")
                .isEqualTo(fromDb1);

        // 2. 测试更新
        OppoAdReportDay record2 = createFullRecord(ftime, ownerId, "2");
        extMapper.insertOrUpdate(record2);

        // 验证更新后的记录
        OppoAdReportDay fromDb2 = mapper.selectByPrimaryKey(record1.getId());
        assertThat(record2)
                .isNotNull()
                .usingRecursiveComparison()
                .ignoringFields("createTime", "updateTime")
                .isEqualTo(fromDb2);
    }

//    @Test
    public void testBatchInsertOrUpdateAllFields() {
        LocalDate ftime = LocalDate.of(2024, 6, 10);
        List<OppoAdReportDay> records = new ArrayList<>();

        // 创建三条记录用于批量插入
        records.add(createFullRecord(ftime, "owner1", "1"));
        records.add(createFullRecord(ftime, "owner2", "2"));
        records.add(createFullRecord(ftime, "owner3", "3"));

        // 执行批量插入
        extMapper.batchInsertOrUpdate(records);

        // 验证插入的记录
        for (OppoAdReportDay record : records) {
            OppoAdReportDay fromDb = getRecordByFtimeAndOwnerId(ftime, record.getOwnerId());
            assertThat(record)
                    .isNotNull()
                    .usingRecursiveComparison()
                    .ignoringFields("id","createTime", "updateTime")
                    .isEqualTo(fromDb);
        }

        // 测试批量更新
        List<OppoAdReportDay> updatedRecords = new ArrayList<>();
        updatedRecords.add(createFullRecord(ftime, "owner1", "4"));
        updatedRecords.add(createFullRecord(ftime, "owner2", "5"));
        updatedRecords.add(createFullRecord(ftime, "owner3", "6"));

        // 执行批量更新
        extMapper.batchInsertOrUpdate(updatedRecords);

        // 验证更新的记录
        for (OppoAdReportDay record : updatedRecords) {
            OppoAdReportDay fromDb = getRecordByFtimeAndOwnerId(ftime, record.getOwnerId());
            assertThat(record)
                    .isNotNull()
                    .usingRecursiveComparison()
                    .ignoringFields("id","createTime", "updateTime")
                    .isEqualTo(fromDb);
        }
    }

    private OppoAdReportDay createFullRecord(LocalDate ftime, String ownerId, String suffix) {
        OppoAdReportDay record = new OppoAdReportDay();
        record.setFtime(ftime);
        record.setOwnerId(ownerId);
        record.setOwnerName("owner" + suffix);
        record.setAdGroupId("group" + suffix);
        record.setAdGroupName("groupName" + suffix);
        record.setAdId("ad" + suffix);
        record.setAdName("adName" + suffix);
        record.setAppId("app" + suffix);
        record.setAppName("appName" + suffix);
        record.setClick("100" + suffix);
        record.setClickPrice("200" + suffix);
        record.setClickRate("0.5" + suffix);
        record.setConvertActive("300" + suffix);
        record.setConvertActivePrice("400" + suffix);
        record.setConvertAppCredit("500" + suffix);
        record.setConvertAppCreditPrice("600" + suffix);
        record.setConvertAppCustom("700" + suffix);
        record.setConvertAppCustomPrice("800" + suffix);
        record.setConvertAppOrder("900" + suffix);
        record.setConvertAppOrderPrice("1000" + suffix);
        record.setConvertAppPay("1100" + suffix);
        record.setConvertAppPayPrice("1200" + suffix);
        record.setConvertDp("1300" + suffix);
        record.setConvertDpPrice("1400" + suffix);
        record.setConvertRegister("1500" + suffix);
        record.setConvertRegisterPrice("1600" + suffix);
        record.setConvertRetention("1700" + suffix);
        record.setConvertRetentionPrice("1800" + suffix);
        record.setCost("1900" + suffix);
        record.setDownload("2000" + suffix);
        record.setDownloadPrice("2100" + suffix);
        record.setDownloadRate("0.6" + suffix);
        record.setDpAppOrderNums("2200" + suffix);
        record.setDpAppOrderPrice("2300" + suffix);
        record.setDpConvertActivationNums("2400" + suffix);
        record.setDpConvertActivationPrice("2500" + suffix);
        record.setDpConvertRegisterNums("2600" + suffix);
        record.setDpConvertRegisterPrice("2700" + suffix);
        record.setDpUdConvertNums("2800" + suffix);
        record.setDpUdConvertPrice("2900" + suffix);
        record.setEcpm("3000" + suffix);
        record.setExpose("3100" + suffix);
        record.setExtensionFlow("flow" + suffix);
        record.setExtensionType("type" + suffix);
        record.setFlowScene("scene" + suffix);
        record.setFormCnt("3200" + suffix);
        record.setFormPrice("3300" + suffix);
        record.setGlobalSpecId("spec" + suffix);
        record.setPlanId("plan" + suffix);
        record.setPlanName("planName" + suffix);
        record.setQuickAppPay("3400" + suffix);
        record.setQuickAppPayPrice("3500" + suffix);
        record.setConvertRetentionRate("0.7" + suffix);
        record.setQuickAppActNum("3600" + suffix);
        record.setQuickAppActCost("3700" + suffix);
        record.setFormPriceRate("0.8" + suffix);
        record.setFormKeyActNums("3800" + suffix);
        record.setFormKeyActPrice("3900" + suffix);
        record.setEffectConsultNums("4000" + suffix);
        record.setEffectConsultPrice("4100" + suffix);
        record.setWechatFocusNums("4200" + suffix);
        record.setWechatFocusPrice("4300" + suffix);
        record.setWebPageBuyNums("4400" + suffix);
        record.setWebPageBuyPrice("4500" + suffix);
        record.setCallUpNums("4600" + suffix);
        record.setCallUpPrice("4700" + suffix);
        record.setQappQuickLnkNums("4800" + suffix);
        record.setQappQuickLnkPrice("4900" + suffix);
        record.setDpConvertRetentionNums("5000" + suffix);
        record.setDpConvertRetentionPrice("5100" + suffix);
        record.setWechatGameRegister("5200" + suffix);
        record.setWechatGameRegisterPrice("5300" + suffix);
        record.setWechatGamePay("5400" + suffix);
        record.setWechatGamePayPrice("5500" + suffix);
        record.setPayNums("5600" + suffix);
        record.setPayPerPrice("5700" + suffix);
        record.setWechatGamePayCost("5800" + suffix);
        record.setFirstPayNum("5900" + suffix);
        record.setWechatGameRoi1("6000" + suffix);
        record.setConvertRetention3("6100" + suffix);
        record.setConvertRetention4("6200" + suffix);
        record.setConvertRetention5("6300" + suffix);
        record.setConvertRetention6("6400" + suffix);
        record.setConvertRetention7("6500" + suffix);
        record.setConvertRetention3Rate("0.31" + suffix);
        record.setConvertRetention4Rate("0.32" + suffix);
        record.setConvertRetention5Rate("0.33" + suffix);
        record.setConvertRetention6Rate("0.34" + suffix);
        record.setConvertRetention7Rate("0.35" + suffix);
        record.setLt7("6600" + suffix);
        record.setLt7Rate("0.36" + suffix);
        record.setRegisterAppPayRate("0.37" + suffix);
        record.setBookNums("6700" + suffix);
        record.setCancelBookNums("6800" + suffix);
        record.setBookDownloadNums("6900" + suffix);
        record.setRoi14("7000" + suffix);
        record.setLtv14("7100" + suffix);
        record.setCateName("cateName" + suffix);
        record.setSubCateName("subCateName" + suffix);
        record.setThirdCateName("thirdCateName" + suffix);
        record.setQuickAppActRate("0.38" + suffix);
        record.setAssignQappCashLtv1PayRoi1("7200" + suffix);
        record.setAssignQappCashLtv1Pay("7300" + suffix);
        record.setConvertDpRate("0.39" + suffix);
        record.setDpAppOrderRate("0.40" + suffix);
        record.setConvertPayCost("7400" + suffix);
        record.setAppRoi("7500" + suffix);
        record.setConvertPerPayPrice("7600" + suffix);
        record.setConvertPerPayNums("7700" + suffix);
        record.setConvertLongRetentionNums("7800" + suffix);
        record.setConvertLongRetentionPrice("7900" + suffix);
        record.setGameAppActNums("8000" + suffix);
        record.setGameAppActPrice("8100" + suffix);
        record.setDpConvertRetentionRate("0.41" + suffix);
        record.setInappPayLtv1Pay("8200" + suffix);
        record.setInappPayLtv1PayRoi1("8300" + suffix);
        record.setFinanCompleNums("8400" + suffix);
        record.setFinanCompleNumsPrice("8500" + suffix);
        record.setFinanCompleConvertAppCreditRate("0.42" + suffix);
        record.setConvertActiveRate("0.43" + suffix);
        record.setQappOsKeyActNumsPrice("8600" + suffix);
        record.setQappOsKeyActNums("8700" + suffix);
        record.setInappPayCost("8800" + suffix);
        record.setAppKeyActNums("8900" + suffix);
        record.setAppKeyActNumsPrice("9000" + suffix);
        record.setOcpcType("ocpcType" + suffix);
        record.setOcpcTypeName("ocpcTypeName" + suffix);
        record.setDeepOcpcType("deepOcpcType" + suffix);
        record.setDeepOcpcTypeName("deepOcpcTypeName" + suffix);
        record.setFirstCnvtNums("9100" + suffix);
        record.setDeepCnvtNums("9200" + suffix);
        record.setFirstCnvtValue("9300" + suffix);
        record.setDeepCnvtValue("9400" + suffix);
        record.setAssignAdLtv7Pay("9500" + suffix);

        return record;
    }

    private OppoAdReportDay getRecordByFtimeAndOwnerId(LocalDate ftime, String ownerId) {
        OppoAdReportDayExample example = new OppoAdReportDayExample();
        example.createCriteria()
                .andFtimeEqualTo(ftime)
                .andOwnerIdEqualTo(ownerId);
        List<OppoAdReportDay> records = mapper.selectByExample(example);
        Assertions.assertEquals(1, records.size(), "应该只有一条匹配的记录");
        return records.get(0);
    }

    private void assertAllFields(OppoAdReportDay expected, OppoAdReportDay actual) {
        Assertions.assertEquals(expected.getFtime(), actual.getFtime());
        Assertions.assertEquals(expected.getOwnerId(), actual.getOwnerId());
        Assertions.assertEquals(expected.getOwnerName(), actual.getOwnerName());
        Assertions.assertEquals(expected.getAdGroupId(), actual.getAdGroupId());
        Assertions.assertEquals(expected.getAdGroupName(), actual.getAdGroupName());
        Assertions.assertEquals(expected.getAdId(), actual.getAdId());
        Assertions.assertEquals(expected.getAdName(), actual.getAdName());
        Assertions.assertEquals(expected.getAppId(), actual.getAppId());
        Assertions.assertEquals(expected.getAppName(), actual.getAppName());
        Assertions.assertEquals(expected.getClick(), actual.getClick());
        Assertions.assertEquals(expected.getClickPrice(), actual.getClickPrice());
        Assertions.assertEquals(expected.getClickRate(), actual.getClickRate());
        Assertions.assertEquals(expected.getConvertActive(), actual.getConvertActive());
        Assertions.assertEquals(expected.getConvertActivePrice(), actual.getConvertActivePrice());
        Assertions.assertEquals(expected.getConvertAppCredit(), actual.getConvertAppCredit());
        Assertions.assertEquals(expected.getConvertAppCreditPrice(), actual.getConvertAppCreditPrice());
        Assertions.assertEquals(expected.getConvertAppCustom(), actual.getConvertAppCustom());
        Assertions.assertEquals(expected.getConvertAppCustomPrice(), actual.getConvertAppCustomPrice());
        Assertions.assertEquals(expected.getConvertAppOrder(), actual.getConvertAppOrder());
        Assertions.assertEquals(expected.getConvertAppOrderPrice(), actual.getConvertAppOrderPrice());
        Assertions.assertEquals(expected.getConvertAppPay(), actual.getConvertAppPay());
        Assertions.assertEquals(expected.getConvertAppPayPrice(), actual.getConvertAppPayPrice());
        Assertions.assertEquals(expected.getConvertDp(), actual.getConvertDp());
        Assertions.assertEquals(expected.getConvertDpPrice(), actual.getConvertDpPrice());
        Assertions.assertEquals(expected.getConvertRegister(), actual.getConvertRegister());
        Assertions.assertEquals(expected.getConvertRegisterPrice(), actual.getConvertRegisterPrice());
        Assertions.assertEquals(expected.getConvertRetention(), actual.getConvertRetention());
        Assertions.assertEquals(expected.getConvertRetentionPrice(), actual.getConvertRetentionPrice());
        Assertions.assertEquals(expected.getCost(), actual.getCost());
        Assertions.assertEquals(expected.getDownload(), actual.getDownload());
        Assertions.assertEquals(expected.getDownloadPrice(), actual.getDownloadPrice());
        Assertions.assertEquals(expected.getDownloadRate(), actual.getDownloadRate());
        Assertions.assertEquals(expected.getDpAppOrderNums(), actual.getDpAppOrderNums());
        Assertions.assertEquals(expected.getDpAppOrderPrice(), actual.getDpAppOrderPrice());
        Assertions.assertEquals(expected.getDpConvertActivationNums(), actual.getDpConvertActivationNums());
        Assertions.assertEquals(expected.getDpConvertActivationPrice(), actual.getDpConvertActivationPrice());
        Assertions.assertEquals(expected.getDpConvertRegisterNums(), actual.getDpConvertRegisterNums());
        Assertions.assertEquals(expected.getDpConvertRegisterPrice(), actual.getDpConvertRegisterPrice());
        Assertions.assertEquals(expected.getDpUdConvertNums(), actual.getDpUdConvertNums());
        Assertions.assertEquals(expected.getDpUdConvertPrice(), actual.getDpUdConvertPrice());
        Assertions.assertEquals(expected.getEcpm(), actual.getEcpm());
        Assertions.assertEquals(expected.getExpose(), actual.getExpose());
        Assertions.assertEquals(expected.getExtensionFlow(), actual.getExtensionFlow());
        Assertions.assertEquals(expected.getExtensionType(), actual.getExtensionType());
        Assertions.assertEquals(expected.getFlowScene(), actual.getFlowScene());
        Assertions.assertEquals(expected.getFormCnt(), actual.getFormCnt());
        Assertions.assertEquals(expected.getFormPrice(), actual.getFormPrice());
        Assertions.assertEquals(expected.getGlobalSpecId(), actual.getGlobalSpecId());
        Assertions.assertEquals(expected.getPlanId(), actual.getPlanId());
        Assertions.assertEquals(expected.getPlanName(), actual.getPlanName());
        Assertions.assertEquals(expected.getQuickAppPay(), actual.getQuickAppPay());
        Assertions.assertEquals(expected.getQuickAppPayPrice(), actual.getQuickAppPayPrice());
        Assertions.assertEquals(expected.getConvertRetentionRate(), actual.getConvertRetentionRate());
        Assertions.assertEquals(expected.getQuickAppActNum(), actual.getQuickAppActNum());
        Assertions.assertEquals(expected.getQuickAppActCost(), actual.getQuickAppActCost());
        Assertions.assertEquals(expected.getFormPriceRate(), actual.getFormPriceRate());
        Assertions.assertEquals(expected.getFormKeyActNums(), actual.getFormKeyActNums());
        Assertions.assertEquals(expected.getFormKeyActPrice(), actual.getFormKeyActPrice());
        Assertions.assertEquals(expected.getEffectConsultNums(), actual.getEffectConsultNums());
        Assertions.assertEquals(expected.getEffectConsultPrice(), actual.getEffectConsultPrice());
        Assertions.assertEquals(expected.getWechatFocusNums(), actual.getWechatFocusNums());
        Assertions.assertEquals(expected.getWechatFocusPrice(), actual.getWechatFocusPrice());
        Assertions.assertEquals(expected.getWebPageBuyNums(), actual.getWebPageBuyNums());
        Assertions.assertEquals(expected.getWebPageBuyPrice(), actual.getWebPageBuyPrice());
        Assertions.assertEquals(expected.getCallUpNums(), actual.getCallUpNums());
        Assertions.assertEquals(expected.getCallUpPrice(), actual.getCallUpPrice());
        Assertions.assertEquals(expected.getQappQuickLnkNums(), actual.getQappQuickLnkNums());
        Assertions.assertEquals(expected.getQappQuickLnkPrice(), actual.getQappQuickLnkPrice());
        Assertions.assertEquals(expected.getDpConvertRetentionNums(), actual.getDpConvertRetentionNums());
        Assertions.assertEquals(expected.getDpConvertRetentionPrice(), actual.getDpConvertRetentionPrice());
        Assertions.assertEquals(expected.getWechatGameRegister(), actual.getWechatGameRegister());
        Assertions.assertEquals(expected.getWechatGameRegisterPrice(), actual.getWechatGameRegisterPrice());
        Assertions.assertEquals(expected.getWechatGamePay(), actual.getWechatGamePay());
        Assertions.assertEquals(expected.getWechatGamePayPrice(), actual.getWechatGamePayPrice());
        Assertions.assertEquals(expected.getPayNums(), actual.getPayNums());
        Assertions.assertEquals(expected.getPayPerPrice(), actual.getPayPerPrice());
        Assertions.assertEquals(expected.getWechatGamePayCost(), actual.getWechatGamePayCost());
        Assertions.assertEquals(expected.getFirstPayNum(), actual.getFirstPayNum());
        Assertions.assertEquals(expected.getWechatGameRoi1(), actual.getWechatGameRoi1());
        Assertions.assertEquals(expected.getConvertRetention3(), actual.getConvertRetention3());
        Assertions.assertEquals(expected.getConvertRetention4(), actual.getConvertRetention4());
        Assertions.assertEquals(expected.getConvertRetention5(), actual.getConvertRetention5());
        Assertions.assertEquals(expected.getConvertRetention6(), actual.getConvertRetention6());
        Assertions.assertEquals(expected.getConvertRetention7(), actual.getConvertRetention7());
        Assertions.assertEquals(expected.getConvertRetention3Rate(), actual.getConvertRetention3Rate());
        Assertions.assertEquals(expected.getConvertRetention4Rate(), actual.getConvertRetention4Rate());
        Assertions.assertEquals(expected.getConvertRetention5Rate(), actual.getConvertRetention5Rate());
        Assertions.assertEquals(expected.getConvertRetention6Rate(), actual.getConvertRetention6Rate());
        Assertions.assertEquals(expected.getConvertRetention7Rate(), actual.getConvertRetention7Rate());
        Assertions.assertEquals(expected.getLt7(), actual.getLt7());
        Assertions.assertEquals(expected.getLt7Rate(), actual.getLt7Rate());
        Assertions.assertEquals(expected.getRegisterAppPayRate(), actual.getRegisterAppPayRate());
        Assertions.assertEquals(expected.getBookNums(), actual.getBookNums());
        Assertions.assertEquals(expected.getCancelBookNums(), actual.getCancelBookNums());
        Assertions.assertEquals(expected.getBookDownloadNums(), actual.getBookDownloadNums());
        Assertions.assertEquals(expected.getRoi14(), actual.getRoi14());
        Assertions.assertEquals(expected.getLtv14(), actual.getLtv14());
        Assertions.assertEquals(expected.getCateName(), actual.getCateName());
        Assertions.assertEquals(expected.getSubCateName(), actual.getSubCateName());
        Assertions.assertEquals(expected.getThirdCateName(), actual.getThirdCateName());
        Assertions.assertEquals(expected.getQuickAppActRate(), actual.getQuickAppActRate());
        Assertions.assertEquals(expected.getAssignQappCashLtv1PayRoi1(), actual.getAssignQappCashLtv1PayRoi1());
        Assertions.assertEquals(expected.getAssignQappCashLtv1Pay(), actual.getAssignQappCashLtv1Pay());
        Assertions.assertEquals(expected.getConvertDpRate(), actual.getConvertDpRate());
        Assertions.assertEquals(expected.getDpAppOrderRate(), actual.getDpAppOrderRate());
        Assertions.assertEquals(expected.getConvertPayCost(), actual.getConvertPayCost());
        Assertions.assertEquals(expected.getAppRoi(), actual.getAppRoi());
        Assertions.assertEquals(expected.getConvertPerPayPrice(), actual.getConvertPerPayPrice());
        Assertions.assertEquals(expected.getConvertPerPayNums(), actual.getConvertPerPayNums());
        Assertions.assertEquals(expected.getConvertLongRetentionNums(), actual.getConvertLongRetentionNums());
        Assertions.assertEquals(expected.getConvertLongRetentionPrice(), actual.getConvertLongRetentionPrice());
        Assertions.assertEquals(expected.getGameAppActNums(), actual.getGameAppActNums());
        Assertions.assertEquals(expected.getGameAppActPrice(), actual.getGameAppActPrice());
        Assertions.assertEquals(expected.getDpConvertRetentionRate(), actual.getDpConvertRetentionRate());
        Assertions.assertEquals(expected.getInappPayLtv1Pay(), actual.getInappPayLtv1Pay());
        Assertions.assertEquals(expected.getInappPayLtv1PayRoi1(), actual.getInappPayLtv1PayRoi1());
        Assertions.assertEquals(expected.getFinanCompleNums(), actual.getFinanCompleNums());
        Assertions.assertEquals(expected.getFinanCompleNumsPrice(), actual.getFinanCompleNumsPrice());
        Assertions.assertEquals(expected.getFinanCompleConvertAppCreditRate(), actual.getFinanCompleConvertAppCreditRate());
        Assertions.assertEquals(expected.getConvertActiveRate(), actual.getConvertActiveRate());
        Assertions.assertEquals(expected.getQappOsKeyActNumsPrice(), actual.getQappOsKeyActNumsPrice());
        Assertions.assertEquals(expected.getQappOsKeyActNums(), actual.getQappOsKeyActNums());
        Assertions.assertEquals(expected.getInappPayCost(), actual.getInappPayCost());
        Assertions.assertEquals(expected.getAppKeyActNums(), actual.getAppKeyActNums());
        Assertions.assertEquals(expected.getAppKeyActNumsPrice(), actual.getAppKeyActNumsPrice());
        Assertions.assertEquals(expected.getOcpcType(), actual.getOcpcType());
        Assertions.assertEquals(expected.getOcpcTypeName(), actual.getOcpcTypeName());
        Assertions.assertEquals(expected.getDeepOcpcType(), actual.getDeepOcpcType());
        Assertions.assertEquals(expected.getDeepOcpcTypeName(), actual.getDeepOcpcTypeName());
        Assertions.assertEquals(expected.getFirstCnvtNums(), actual.getFirstCnvtNums());
        Assertions.assertEquals(expected.getDeepCnvtNums(), actual.getDeepCnvtNums());
        Assertions.assertEquals(expected.getFirstCnvtValue(), actual.getFirstCnvtValue());
        Assertions.assertEquals(expected.getDeepCnvtValue(), actual.getDeepCnvtValue());
        Assertions.assertEquals(expected.getAssignAdLtv7Pay(), actual.getAssignAdLtv7Pay());
    }
}
