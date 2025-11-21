package com.banking.core.aml;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CoreAmlApplication {
    public static void main(String[] args) {
        SpringApplication.run(CoreAmlApplication.class, args);
    }
}
