package com.banking.core.customers.multitenant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * TenantContext holds the current tenant id in a ThreadLocal.
 */
public final class TenantContext {

    private static final Logger LOGGER = LoggerFactory.getLogger(TenantContext.class);
    private static final ThreadLocal<String> TENANT = new ThreadLocal<>();

    private TenantContext() { }

    public static void setTenant(String tenantId) {
        if (tenantId == null || tenantId.isBlank()) {
            LOGGER.debug("Attempted to set null/blank tenant - ignoring");
            return;
        }
        LOGGER.debug("Setting tenant: {}", tenantId);
        TENANT.set(tenantId);
    }

    public static String getTenant() {
        return TENANT.get();
    }

    public static void clear() {
        LOGGER.debug("Clearing tenant");
        TENANT.remove();
    }
}
