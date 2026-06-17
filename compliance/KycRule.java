package com.tentoftrials.compliance;

import java.util.*;
import java.util.logging.Logger;

public class KycRule implements AuditRule {
    private static final Logger LOGGER = Logger.getLogger("KycRule");

    @Override
    public String getRuleType() {
        return "KYC";
    }

    @Override
    public ComplianceAuditor.ComplianceResult audit(Map<String, Object> data) {
        Collection<String> violations = new ArrayList<>();
        String userId = (String) data.getOrDefault("user_id", "unknown");
        LOGGER.info("KYC check for user " + userId);

        Object kycStatus = data.get("kyc_status");
        if (kycStatus == null || kycStatus.equals("pending")) {
            violations.add("User " + userId + " has not completed KYC.");
        }

        Object pepStatus = data.get("is_pep");
        if (pepStatus instanceof Boolean && (Boolean) pepStatus) {
            violations.add("PEP status detected. Enhanced due diligence required.");
        }

        return new ComplianceAuditor.ComplianceResult(
            violations.isEmpty(), 
            violations,
            violations.isEmpty() ? "KYC check passed" : "KYC check failed: " + String.join("; ", violations)
        );
    }
}
