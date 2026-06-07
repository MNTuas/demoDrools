package com.demo.commission.domain;

import java.time.LocalDate;

public record PolicyConfig(
        Long id,
        String policyCode,
        String policyName,
        String policyType,
        String executionMode,
        String policyGroup,
        String description,
        LocalDate startDate,
        LocalDate endDate,
        Integer priority,
        String status,
        String createdAt,
        String updatedAt
) {
}