package com.demo.commission.dto;

import java.math.BigDecimal;
import java.util.Map;

public record CommissionCalculateResponse(
        String contractCode,
        String agentCode,
        Map<String, BigDecimal> ruleResults,
        BigDecimal agentTotal,
        BigDecimal f1Total,
        BigDecimal f2Total
) {
}