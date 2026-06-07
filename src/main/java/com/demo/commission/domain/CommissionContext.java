package com.demo.commission.domain;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class CommissionContext {

    private final Map<String, Object> variables = new HashMap<>();
    private final Map<String, BigDecimal> results = new HashMap<>();

    public void put(String key, Object value) {
        variables.put(key, value);
    }

    public Object get(String key) {
        return variables.get(key);
    }

    public String getString(String key) {
        Object value = variables.get(key);
        return value == null ? null : value.toString();
    }

    public Boolean getBoolean(String key) {
        Object value = variables.get(key);
        if (value == null) return false;
        if (value instanceof Boolean b) return b;
        return Boolean.parseBoolean(value.toString());
    }

    public BigDecimal getDecimal(String key) {
        Object value = variables.get(key);
        if (value == null) return BigDecimal.ZERO;
        if (value instanceof BigDecimal b) return b;
        if (value instanceof Number n) return BigDecimal.valueOf(n.doubleValue());
        return new BigDecimal(value.toString());
    }

    public void addResult(String ruleCode, BigDecimal amount) {
        results.put(ruleCode, amount);
        variables.put(ruleCode, amount);

        if ("PRODUCT_COMMISSION".equals(ruleCode)) {
            variables.put("BASE_COMMISSION", amount);
        }
    }

    public Map<String, Object> getVariables() {
        return variables;
    }

    public Map<String, BigDecimal> getResults() {
        return results;
    }
}