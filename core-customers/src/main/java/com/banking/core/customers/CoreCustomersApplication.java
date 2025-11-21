package com.banking.core.customers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CoreCustomersApplication {
    public static void main(String[] args) {
        SpringApplication.run(CoreCustomersApplication.class, args);
    }
}
