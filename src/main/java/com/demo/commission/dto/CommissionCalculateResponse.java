package com.demo.commission.dto;

import java.math.BigDecimal;
import java.util.Map;

public record CommissionCalculateResponse(
        String executionMode,
        String referenceCode,
        String orderCode,
        String receiverCode,
        String receiverType,
        Map<String, BigDecimal> ruleResults,
        BigDecimal totalAmount
) {
}