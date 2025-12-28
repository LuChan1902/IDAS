package com.scali.experiment.text;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ExperimenttextApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExperimenttextApplication.class, args);
    }
}