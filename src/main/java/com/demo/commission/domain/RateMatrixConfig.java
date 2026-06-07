package com.demo.commission.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

public record RateMatrixConfig(
        Long id,
        Long ruleId,
        String rateCode,
        String rateName,
        BigDecimal rateValue,
        String rateType,
        LocalDate effectiveFrom,
        LocalDate effectiveTo,
        Integer priority,
        String status,
        String createdAt,
        String updatedAt
) {
}