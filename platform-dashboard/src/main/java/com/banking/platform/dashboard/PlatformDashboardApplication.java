package com.banking.platform.dashboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class PlatformDashboardApplication {
    public static void main(String[] args) {
        SpringApplication.run(PlatformDashboardApplication.class, args);
    }
}
