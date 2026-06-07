package com.demo.commission.dto;

import java.math.BigDecimal;

public record CommissionCalculateRequest(
        String executionMode,
        String referenceType,
        String referenceCode,
        String orderCode,
        String receiverCode,
        String receiverType,
        String receiverRank,
        String sellerCode,
        String sellerRank,
        String productCode,
        String channel,
        String regionCode,
        String taskCode,
        BigDecimal premiumExTax,
        BigDecimal premiumAmount,
        BigDecimal ape,
        BigDecimal kpi,
        BigDecimal teamApe,
        BigDecimal monthlyTotalPremium,
        String orderStatus,
        String contractStatus,
        Boolean certificateIssued,
        String periodMonth,
        String effectiveDate,
        String transactionDate,
        String currency
) {
}