package com.demo.commission.dto;

import java.math.BigDecimal;

public record CommissionCalculateRequest(
        String contractCode,
        String agentCode,
        String productCode,
        String productGroup,
        String channel,
        String region,
        String regionGroup,
        String rank,
        String rankGroup,
        BigDecimal ape,
        BigDecimal kpi,
        BigDecimal teamApe,
        Boolean hasF1,
        Boolean hasF2
) {
}