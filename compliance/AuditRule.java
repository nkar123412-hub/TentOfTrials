package com.tentoftrials.compliance;

import java.util.Map;

/**
 * Interface for a single compliance audit rule.
 */
public interface AuditRule {
    /**
     * Performs a compliance check on the provided data.
     * 
     * @param data The data to audit.
     * @return The result of the compliance check.
     */
    ComplianceAuditor.ComplianceResult audit(Map<String, Object> data);

    /**
     * Returns the unique identifier for this rule (e.g., "KYC", "AML").
     */
    String getRuleType();
}
