package com.banking.core.loans;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CoreLoansApplication {
    public static void main(String[] args) {
        SpringApplication.run(CoreLoansApplication.class, args);
    }
}
