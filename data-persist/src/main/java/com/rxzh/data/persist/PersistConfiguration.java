package com.rxzh.data.persist;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan(basePackageClasses = {PersistConfiguration.class})
public class PersistConfiguration {}
