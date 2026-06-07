package com.demo.commission.domain;

import java.time.LocalDate;

public record PolicyAssignmentConfig(
        Long id,
        Long policyId,
        String assignmentType,
        String assignmentOperator,
        String assignmentValue,
        LocalDate effectiveFrom,
        LocalDate effectiveTo,
        String status,
        String createdAt,
        String updatedAt
) {
}