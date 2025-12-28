package com.scali.auth;

import com.alibaba.csp.sentinel.transport.config.TransportConfig;
import com.scali.admin.api.UserFeignClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

/**
 * @Author:HE
 * @Date:Created in 21:49 2023/4/1
 * @Description:
 */

@SpringBootApplication
@EnableDiscoveryClient
@EnableWebSecurity
@EnableFeignClients(basePackageClasses = {UserFeignClient.class})
public class AuthApplication {
    public static void main(String[] args) {
        SpringApplication.run(AuthApplication.class, args);
    }
}
