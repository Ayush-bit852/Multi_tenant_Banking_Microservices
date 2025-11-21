package com.banking.core.loans.multitenant;

import jakarta.servlet.Filter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TenantFilterConfiguration {

    @Bean
    public Filter tenantFilter() {
        return new TenantFilter();
    }
}
