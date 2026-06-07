package com.demo.commission.service;

import com.demo.commission.domain.CommissionContext;
import com.demo.commission.domain.CommissionRuleConfig;
import com.demo.commission.domain.PolicyConfig;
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

        BigDecimal agentTotal =
                context.getResults().getOrDefault("PRODUCT_COMMISSION", BigDecimal.ZERO)
                        .add(context.getResults().getOrDefault("KPI_BONUS", BigDecimal.ZERO))
                        .add(context.getResults().getOrDefault("TEAM_BONUS", BigDecimal.ZERO));

        BigDecimal f1Total = context.getResults().getOrDefault("F1_OVERRIDE", BigDecimal.ZERO);
        BigDecimal f2Total = context.getResults().getOrDefault("F2_OVERRIDE", BigDecimal.ZERO);

        return new CommissionCalculateResponse(
                request.contractCode(),
                request.agentCode(),
                context.getResults(),
                agentTotal,
                f1Total,
                f2Total
        );
    }

    private CommissionContext buildContext(CommissionCalculateRequest request) {
        CommissionContext context = new CommissionContext();

        context.put("APE", request.ape());
        context.put("PRODUCT_CODE", request.productCode());
        context.put("PRODUCT_GROUP", request.productGroup());
        context.put("CHANNEL", request.channel());
        context.put("REGION", request.region());
        context.put("REGION_GROUP", request.regionGroup());
        context.put("RANK", request.rank());
        context.put("RANK_GROUP", request.rankGroup());
        context.put("KPI", request.kpi());
        context.put("TEAM_APE", request.teamApe());
        context.put("HAS_F1", request.hasF1());
        context.put("HAS_F2", request.hasF2());

        return context;
    }
}