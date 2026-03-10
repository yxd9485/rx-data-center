package com.rxzh.data.manage;

import javax.annotation.Resource;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScans;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import com.rxzh.data.config.CommonConfiguration;
import com.rxzh.data.persist.PersistConfiguration;
import com.rxzh.data.persist.dao.rx.data.model.RtaCombinedInfoWithBLOBs;
import com.rxzh.data.persist.service.RtaCombinedInfoPersistService;

//@SpringBootTest
//@ComponentScans(value = {@ComponentScan(basePackageClasses = {PersistConfiguration.class, CommonConfiguration.class})})
//@ActiveProfiles("dev")
//@EnableDiscoveryClient
class DataServiceApplicationTests {

	@Resource
	private RtaCombinedInfoPersistService rtaCombinedInfoPersistService;


//	@Test
	@Transactional(rollbackFor = Exception.class)
	void contextLoads() {
		RtaCombinedInfoWithBLOBs rtaCombinedInfoWithBLOBs = new RtaCombinedInfoWithBLOBs();
		rtaCombinedInfoWithBLOBs.setReqId("222222");



		rtaCombinedInfoPersistService.insertSelective(rtaCombinedInfoWithBLOBs);


		System.out.println("nnnnnnnnnnn");

	}

}
