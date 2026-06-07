package com.demo.commission.domain;

public record RuleConditionConfig(
        Long id,
        Long ruleId,
        String variableCode,
        String operator,
        String compareValue,
        String compareValueType,
        String compareVariableCode,
        Integer logicalGroup,
        Integer conditionOrder,
        String logicalOperator,
        String createdAt,
        String updatedAt
) {
}