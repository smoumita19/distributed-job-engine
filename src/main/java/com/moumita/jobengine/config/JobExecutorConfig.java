package com.moumita.jobengine.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class JobExecutorConfig {

    @Bean(name = "jobWorkerExecutor")
    public ExecutorService jobWorkerExecutor() {
        return Executors.newFixedThreadPool(4);
    }
}
