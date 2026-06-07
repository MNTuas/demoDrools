package com.demo.commission.service;

import com.demo.commission.domain.CommissionContext;
import com.demo.commission.domain.CommissionRuleConfig;
import com.demo.commission.domain.PolicyConfig;
import com.demo.commission.dto.CommissionBatchCalculateRequest;
import com.demo.commission.dto.CommissionBatchCalculateResponse;
import com.demo.commission.dto.CommissionCalculateRequest;
import com.demo.commission.dto.CommissionCalculateResponse;
import com.demo.commission.mock.MockDatabase;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

@Service
public class CommissionEngineService {

    private final MockDatabase db;
    private final PolicyResolverService policyResolverService;
    private final CommissionCalculationService calculationService;
    private final KieContainer kieContainer;

    public CommissionEngineService(
            MockDatabase db,
            PolicyResolverService policyResolverService,
            CommissionCalculationService calculationService,
            KieContainer kieContainer
    ) {
        this.db = db;
        this.policyResolverService = policyResolverService;
        this.calculationService = calculationService;
        this.kieContainer = kieContainer;
    }

    public CommissionCalculateResponse calculate(CommissionCalculateRequest request) {
        CommissionContext context = buildContext(request);

        List<PolicyConfig> matchedPolicies = policyResolverService.resolvePolicies(
                context,
                db.policies(),
                db.policyAssignments()
        );

        List<Long> matchedPolicyIds = matchedPolicies.stream()
                .map(PolicyConfig::id)
                .toList();

        List<CommissionRuleConfig> rulesToRun = db.rules().stream()
                .filter(r -> matchedPolicyIds.contains(r.policyId()))
                .sorted(Comparator.comparing(CommissionRuleConfig::priority))
                .toList();

        KieSession kieSession = kieContainer.newKieSession("commissionKSession");

        try {
            kieSession.setGlobal("calculationService", calculationService);
            kieSession.insert(context);

            for (CommissionRuleConfig rule : rulesToRun) {
                kieSession.insert(rule);
            }

            kieSession.getAgenda().getAgendaGroup("COMMISSION").setFocus();
            kieSession.fireAllRules();
        } finally {
            kieSession.dispose();
        }

        BigDecimal totalAmount = context.getResults().values().stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new CommissionCalculateResponse(
                request.executionMode(),
                request.referenceCode(),
                request.orderCode(),
                request.receiverCode(),
                request.receiverType(),
                context.getResults(),
                totalAmount
        );
    }

    public CommissionBatchCalculateResponse calculateBatch(CommissionBatchCalculateRequest request) {
        List<CommissionCalculateResponse> results = request.items().stream()
                .map(item -> calculate(fillBatchCommonFields(request, item)))
                .toList();

        BigDecimal totalAmount = results.stream()
                .map(CommissionCalculateResponse::totalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new CommissionBatchCalculateResponse(
                request.executionMode(),
                request.periodMonth(),
                results,
                totalAmount
        );
    }

    private CommissionCalculateRequest fillBatchCommonFields(
            CommissionBatchCalculateRequest batch,
            CommissionCalculateRequest item
    ) {
        return new CommissionCalculateRequest(
                batch.executionMode(),
                item.referenceType(),
                item.referenceCode(),
                item.orderCode(),
                item.receiverCode(),
                item.receiverType(),
                item.receiverRank(),
                item.sellerCode(),
                item.sellerRank(),
                item.productCode(),
                item.channel(),
                item.regionCode(),
                item.taskCode(),
                item.premiumExTax(),
                item.premiumAmount(),
                item.ape(),
                item.kpi(),
                item.teamApe(),
                item.monthlyTotalPremium(),
                item.orderStatus(),
                item.contractStatus(),
                item.certificateIssued(),
                batch.periodMonth(),
                batch.effectiveDate(),
                batch.transactionDate(),
                batch.currency()
        );
    }

    private CommissionContext buildContext(CommissionCalculateRequest request) {
        CommissionContext context = new CommissionContext();

        context.put("EXECUTION_MODE", request.executionMode());

        context.put("REFERENCE_TYPE", request.referenceType());
        context.put("REFERENCE_CODE", request.referenceCode());
        context.put("ORDER_CODE", request.orderCode());

        context.put("RECEIVER_CODE", request.receiverCode());
        context.put("RECEIVER_TYPE", request.receiverType());
        context.put("RECEIVER_RANK", request.receiverRank());

        context.put("SELLER_CODE", request.sellerCode());
        context.put("SELLER_RANK", request.sellerRank());

        context.put("PRODUCT_CODE", request.productCode());
        context.put("CHANNEL", request.channel());
        context.put("REGION_CODE", request.regionCode());
        context.put("TASK_CODE", request.taskCode());

        context.put("PREMIUM_EX_TAX", request.premiumExTax());
        context.put("PREMIUM_AMOUNT", request.premiumAmount());
        context.put("APE", request.ape());

        context.put("KPI", request.kpi());
        context.put("TEAM_APE", request.teamApe());
        context.put("MONTHLY_TOTAL_PREMIUM", request.monthlyTotalPremium());

        context.put("ORDER_STATUS", request.orderStatus());
        context.put("CONTRACT_STATUS", request.contractStatus());
        context.put("CERTIFICATE_ISSUED", request.certificateIssued());

        context.put("PERIOD_MONTH", request.periodMonth());
        context.put("EFFECTIVE_DATE", request.effectiveDate());
        context.put("TRANSACTION_DATE", request.transactionDate());

        context.put("CURRENCY", request.currency());

        return context;
    }
}