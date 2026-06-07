package com.demo.commission.dto;

import java.math.BigDecimal;
import java.util.List;

public record CommissionBatchCalculateResponse(
        String executionMode,
        String periodMonth,
        List<CommissionCalculateResponse> results,
        BigDecimal totalAmount
) {
}