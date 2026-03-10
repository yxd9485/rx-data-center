package com.rxzh.data.persist.config;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

import javax.sql.DataSource;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/9/30 14:33
 */
@Configuration
@MapperScan(basePackages = {RxDataConfiguration.MYBATIS_MAPPER_PACKAGES},
    sqlSessionTemplateRef = RxDataConfiguration.SESSION_TEMPLATE_BEAN_NAME)
public class RxDataConfiguration {
    /**
     * 以下两项DB_NAME和BASE_DAO_PKG需要根据数据库名和包名对应进行修改
     */
    private static final String DB_NAME = "rx.data";
    static final String SESSION_TEMPLATE_BEAN_NAME = DB_NAME + "SqlSessionTemplate";
    private static final String RX_DAO_PKG = "com.rxzh.data.persist.dao";
    static final String MYBATIS_MAPPER_PACKAGES = RX_DAO_PKG + "." + DB_NAME + ".mapper";
    private static final String MAPPER_LOCATION = "classpath:mapper/**/*.xml";
    private static final String MYBATIS_MODEL_PACKAGES = RX_DAO_PKG + "." + DB_NAME + ".model";
    private static final String DS_PREFIX = "spring.datasource.hikari." + DB_NAME;
    private static final String DS_BEAN_NAME = DB_NAME + "DataSource";
    private static final String SF_BEAN_NAME = DB_NAME + "SqlSessionFactory";

    public static final String TRAN_MGR_BEAN_NAME = DB_NAME + "TransactionManager";

    @Bean(name = DS_BEAN_NAME)
    @ConfigurationProperties(prefix = DS_PREFIX)
    public DataSource initDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = SF_BEAN_NAME)
    public SqlSessionFactory initSqlSessionFactory(@Qualifier(DS_BEAN_NAME) DataSource dataSource) throws Exception {
        // 解决myBatis下 不能嵌套jar文件的问题
        SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();

        // 指定数据源(这个必须有，否则报错)
        factoryBean.setDataSource(dataSource);
        factoryBean.setTypeAliasesPackage(MYBATIS_MODEL_PACKAGES);
        factoryBean.setMapperLocations(new PathMatchingResourcePatternResolver().getResources(MAPPER_LOCATION));
        return factoryBean.getObject();
    }

    @Bean(name = TRAN_MGR_BEAN_NAME)
    public DataSourceTransactionManager initTransactionManager(@Qualifier(DS_BEAN_NAME) DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean(name = SESSION_TEMPLATE_BEAN_NAME)
    public SqlSessionTemplate initSqlSessionTemplate(@Qualifier(SF_BEAN_NAME) SqlSessionFactory sqlSessionFactory) {
        return new SqlSessionTemplate(sqlSessionFactory);
    }
}
