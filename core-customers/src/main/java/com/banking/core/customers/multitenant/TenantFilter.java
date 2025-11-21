package com.banking.core.customers.multitenant;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;

/**
 * Servlet filter that extracts X-Tenant-ID header and sets TenantContext.
 */
public class TenantFilter implements Filter {

    private static final String HEADER = "X-Tenant-ID";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        try {
            if (request instanceof HttpServletRequest) {
                String tenant = ((HttpServletRequest) request).getHeader(HEADER);
                if (tenant != null && !tenant.isBlank()) {
                    TenantContext.setTenant(tenant);
                }
            }
            chain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }
}
