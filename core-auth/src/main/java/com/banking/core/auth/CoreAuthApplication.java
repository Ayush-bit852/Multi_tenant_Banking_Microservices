package com.banking.core.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CoreAuthApplication {
    public static void main(String[] args) {
        SpringApplication.run(CoreAuthApplication.class, args);
    }
}
