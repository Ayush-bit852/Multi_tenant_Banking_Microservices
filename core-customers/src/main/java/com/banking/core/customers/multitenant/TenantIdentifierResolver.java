package com.banking.core.customers.multitenant;

import org.hibernate.context.spi.CurrentTenantIdentifierResolver;

/**
 * Resolves current tenant identifier for Hibernate multi-tenancy.
 */
public class TenantIdentifierResolver implements CurrentTenantIdentifierResolver {

    private static final String DEFAULT_TENANT = "public";

    @Override
    public String resolveCurrentTenantIdentifier() {
        String tenant = TenantContext.getTenant();
        return (tenant != null) ? tenant : DEFAULT_TENANT;
    }

    @Override
    public boolean validateExistingCurrentSessions() {
        return true;
    }
}
