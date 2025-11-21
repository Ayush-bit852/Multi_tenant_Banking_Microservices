package com.banking.core.accounts.multitenant;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TenantFilterConfiguration {

    @Bean
    public FilterRegistrationBean<com.banking.core.auth.multitenant.TenantFilter> tenantFilter() {
        FilterRegistrationBean<com.banking.core.auth.multitenant.TenantFilter> reg = new FilterRegistrationBean<>();
        reg.setFilter(new com.banking.core.auth.multitenant.TenantFilter());
        reg.addUrlPatterns("/*");
        reg.setOrder(1);
        return reg;
    }
}
