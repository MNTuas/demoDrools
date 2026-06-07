package com.demo.commission.domain;

import java.math.BigDecimal;

public record TierConfig(
        Long id,
        Long ruleId,
        String variableCode,
        BigDecimal minValue,
        BigDecimal maxValue,
        String bonusType,
        BigDecimal bonusValue,
        Integer priority,
        String status,
        String createdAt,
        String updatedAt
) {
}