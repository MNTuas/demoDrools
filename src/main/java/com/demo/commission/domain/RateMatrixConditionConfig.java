package com.demo.commission.domain;

public record RateMatrixConditionConfig(
        Long id,
        Long rateMatrixId,
        String variableCode,
        String operator,
        String compareValue,
        String compareValueType,
        String compareVariableCode,
        Integer conditionOrder,
        String createdAt,
        String updatedAt
) {
}