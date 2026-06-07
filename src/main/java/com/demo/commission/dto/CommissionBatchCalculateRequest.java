package com.demo.commission.dto;

import java.util.List;

public record CommissionBatchCalculateRequest(
        String executionMode,
        String periodMonth,
        String effectiveDate,
        String transactionDate,
        String currency,
        List<CommissionCalculateRequest> items
) {
}
