package com.rxzh.data.manage.async;

import java.util.concurrent.Executor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/10/4 12:17
 */
@EnableAsync
@Component
public class AsyncConfiguration {
    public static final String ASYNC_EXEC_NAME = "async-executor";
    private static final Logger logger = LoggerFactory.getLogger(AsyncConfiguration.class);
    private static final int DEFAULT_MAX_POOL_SIZE = 100;
    private static final int DEFAULT_CORE_POOL_SIZE = 20;
    private static final int DEFAULT_QUEUE_CAPACITY = 100;

    @Value("${thread.executor.max-pool-size:100}")
    private int maxPoolSize;
    @Value("${thread.executor.executor.core-pool-size:20}")
    private int corePollSize;
    @Value("${thread.executor.executor.queue-capacity:100}")
    private int queueCapacity;

    @Primary
    @Bean(ASYNC_EXEC_NAME)
    public Executor initAsync() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        if (corePollSize < 1) {
            corePollSize = DEFAULT_CORE_POOL_SIZE;
        }

        if (maxPoolSize < 1) {
            maxPoolSize = DEFAULT_MAX_POOL_SIZE;
        }

        if (queueCapacity < 1) {
            queueCapacity = DEFAULT_QUEUE_CAPACITY;
        }

        executor.setCorePoolSize(corePollSize);
        executor.setMaxPoolSize(maxPoolSize);
        executor.setQueueCapacity(queueCapacity);
        executor.setThreadNamePrefix("async-executor-");
        executor.initialize();
        logger.info("{} {} {} {} {} initialized", executor.getThreadNamePrefix(), executor, corePollSize, maxPoolSize,
            queueCapacity);
        return executor;
    }

    public int getMaxPoolSize() {
        return maxPoolSize;
    }

    public void setMaxPoolSize(int maxPoolSize) {
        this.maxPoolSize = maxPoolSize;
    }

    public int getCorePollSize() {
        return corePollSize;
    }

    public void setCorePollSize(int corePollSize) {
        this.corePollSize = corePollSize;
    }

    public int getQueueCapacity() {
        return queueCapacity;
    }

    public void setQueueCapacity(int queueCapacity) {
        this.queueCapacity = queueCapacity;
    }

}
