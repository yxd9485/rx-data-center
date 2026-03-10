package com.rxzh.data.manage;

import com.rxzh.data.config.CommonConfiguration;
import com.rxzh.data.persist.PersistConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScans;

@SpringBootApplication
@ComponentScans(value = {@ComponentScan(basePackageClasses = {PersistConfiguration.class, CommonConfiguration.class})})
public class DataServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(com.rxzh.data.manage.DataServiceApplication.class, args);


    }
/*
    @Bean
    public ContextClosedOnceListener contextClosedOnceListener() {
        return new ContextClosedOnceListener();
    }
*/

}
