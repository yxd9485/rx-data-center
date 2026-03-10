package com.rxzh.data.manage.cache;

import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceClientConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettucePoolingClientConfiguration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.time.Duration;

/**
 * description: 支付redis配置<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/10/4 11:29
 */
@Configuration
public class RxRedisConfiguration extends BaseRedisPoolConfiguration {
    private static final String REDIS_NAME = "rx";
    public static final String REDIS_TEMPLATE_NAME = REDIS_NAME + "RedisTemplate";
    public static final String REDIS_STRING_TEMPLATE_NAME = REDIS_NAME + "StringRedisTemplate";
    private static final String REDIS_CONFIGURATION_BEAN_NAME = REDIS_NAME + "RedisConfigurationBean";
    private static final String REDIS_CONNECTION_FACTORY_BEAN_NAME = REDIS_NAME + "RedisConnectionFactory";

    @Primary
    @Bean(name = REDIS_CONFIGURATION_BEAN_NAME)
    @ConfigurationProperties(prefix = REDIS_PREFIX + "." + REDIS_NAME)
    public RedisStandaloneConfiguration redisStandaloneConfiguration() {
        return new RedisStandaloneConfiguration();
    }

    @Primary
    @Bean(name = REDIS_CONNECTION_FACTORY_BEAN_NAME)
    public LettuceConnectionFactory connectionFactory(
        @Qualifier(REDIS_CONFIGURATION_BEAN_NAME) RedisStandaloneConfiguration redisStandaloneConfiguration) {
        GenericObjectPoolConfig<?> poolConfig = createObjectPoolConfig();
        LettuceClientConfiguration clientConfiguration = LettucePoolingClientConfiguration.builder()
            .poolConfig(poolConfig).commandTimeout(Duration.ofMillis(poolConfig.getMaxWaitMillis())).build();
        return new LettuceConnectionFactory(redisStandaloneConfiguration, clientConfiguration);
    }

    @Primary
    @Bean(name = REDIS_STRING_TEMPLATE_NAME)
    public StringRedisTemplate stringRedisTemplate(
        @Qualifier(REDIS_CONNECTION_FACTORY_BEAN_NAME) LettuceConnectionFactory lettuceConnectionFactory) {
        StringRedisTemplate stringRedisTemplate = new StringRedisTemplate();
        stringRedisTemplate.setConnectionFactory(lettuceConnectionFactory);
        return stringRedisTemplate;
    }

    @Primary
    @Bean(name = REDIS_TEMPLATE_NAME)
    public RedisTemplate<String, Object> redisTemplate(
        @Qualifier(REDIS_CONNECTION_FACTORY_BEAN_NAME) LettuceConnectionFactory lettuceConnectionFactory) {
        RedisTemplate<String, Object> redisTemplate = createRedisTemplate();
        redisTemplate.setConnectionFactory(lettuceConnectionFactory);
        return redisTemplate;
    }

    @Bean
    public StringRedisTemplate jdTakeOutStringRedisTemplate(
            @Qualifier(REDIS_CONNECTION_FACTORY_BEAN_NAME) LettuceConnectionFactory lettuceConnectionFactory) {
        StringRedisTemplate stringRedisTemplate = new StringRedisTemplate();
        stringRedisTemplate.setConnectionFactory(lettuceConnectionFactory);
        return stringRedisTemplate;
    }
}
