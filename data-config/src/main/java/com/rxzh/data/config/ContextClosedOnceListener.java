package com.rxzh.data.config;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;

import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/9/30 14:14
 */
@Configuration
public class ContextClosedOnceListener {
    private final Logger logger = LoggerFactory.getLogger(ContextClosedOnceListener.class);

    @EventListener
    public void handleContextClosed(ContextClosedEvent event) {
        logger.info("context closed event fired. {}", event);

        try {
            ThreadPoolExecutor executor = new ThreadPoolExecutor(1, 2, 0L, TimeUnit.MILLISECONDS,
                new LinkedBlockingQueue<>(16), new ThreadFactoryBuilder().setNameFormat("shutdown-exec-%d").build());
            executor.execute(() -> {
                try {
                    logger.info("handle context closed execute starting...");
                    TimeUnit.SECONDS.sleep(new Random().nextInt(5) + 10);
                    logger.info("handle context closed execute finished.");
                    Runtime.getRuntime().exit(1);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        } catch (Exception ignored) {
        }
    }
}
