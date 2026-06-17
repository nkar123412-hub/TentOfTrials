package com.tentoftrials.compliance;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class RuleRegistry {
    private final Map<String, AuditRule> rules = new ConcurrentHashMap<>();

    public void registerRule(AuditRule rule) {
        rules.put(rule.getRuleType(), rule);
    }

    public Optional<AuditRule> getRule(String checkType) {
        return Optional.ofNullable(rules.get(checkType));
    }

    public Set<String> getRegisteredTypes() {
        return rules.keySet();
    }
}
