package com.scali.filesize;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableDiscoveryClient
@EnableAsync
public class ExperimentInfoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExperimentInfoApplication.class, args);
    }

}
