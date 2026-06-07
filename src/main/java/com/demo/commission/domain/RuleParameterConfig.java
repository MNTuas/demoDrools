package com.demo.commission.domain;

import java.time.LocalDate;

public record RuleParameterConfig(
        Long id,
        Long ruleId,
        String parameterCode,
        String variableCode,
        String parameterValue,
        String dataType,
        LocalDate effectiveFrom,
        LocalDate effectiveTo,
        String status,
        String createdAt,
        String updatedAt
) {
}