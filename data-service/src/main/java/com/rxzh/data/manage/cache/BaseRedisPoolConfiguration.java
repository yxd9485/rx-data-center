package com.rxzh.data.manage.cache;

import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Scope;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

/**
 * description: redis缓存公共类<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/10/4 11:27
 */
public class BaseRedisPoolConfiguration {
    protected static final String REDIS_PREFIX = "spring.redis";
    private static final String POOL_PREFIX = "spring.redis.pool";

    @Bean
    @Scope(value = "prototype")
    @ConfigurationProperties(prefix = POOL_PREFIX)
    public GenericObjectPoolConfig<?> createObjectPoolConfig() {
        return new GenericObjectPoolConfig<>();
    }

    protected RedisTemplate<String, Object> createRedisTemplate() {
        RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();
        redisTemplate.setKeySerializer(new StringRedisSerializer());
        redisTemplate.setValueSerializer(new StringRedisSerializer());
        redisTemplate.setHashKeySerializer(new StringRedisSerializer());
        redisTemplate.setHashValueSerializer(new StringRedisSerializer());
        redisTemplate.setDefaultSerializer(new StringRedisSerializer());
        return redisTemplate;
    }
}
