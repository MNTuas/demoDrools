package com.demo.commission.domain;

public record VariableConfig(
        Long id,
        String variableCode,
        String variableName,
        String variableType,
        String dataType,
        String sourceType,
        String sourceObject,
        String sourceField,
        String defaultValue,
        Boolean isRequired,
        String description,
        String createdAt,
        String updatedAt
) {
}