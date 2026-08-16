package com.moumita.jobengine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DistributedJobEngineApplication {

    public static void main(String[] args) {

        SpringApplication.run(DistributedJobEngineApplication.class,
                args);
    }

}
