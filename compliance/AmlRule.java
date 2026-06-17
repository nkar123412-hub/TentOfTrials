package com.tentoftrials.compliance;

import java.util.*;

public class AmlRule implements AuditRule {
    private static final double AML_THRESHOLD = 10000.00;

    @Override
    public String getRuleType() {
        return "AML";
    }

    @Override
    public ComplianceAuditor.ComplianceResult audit(Map<String, Object> data) {
        Collection<String> violations = new ArrayList<>();
        Object amount = data.get("transaction_amount");
        if (amount instanceof Number && ((Number) amount).doubleValue() > AML_THRESHOLD) {
            violations.add("Transaction exceeds AML threshold of $" + AML_THRESHOLD);
        }
        return new ComplianceAuditor.ComplianceResult(
            violations.isEmpty(), 
            violations,
            violations.isEmpty() ? "AML check passed" : "AML flagged: " + String.join("; ", violations)
        );
    }
}
