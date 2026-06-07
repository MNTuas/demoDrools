package com.demo.commission;

import com.demo.commission.domain.CommissionContext;
import com.demo.commission.domain.CommissionRuleConfig;
import com.demo.commission.domain.PolicyConfig;
import com.demo.commission.mock.MockDatabase;
import com.demo.commission.service.CommissionCalculationService;
import com.demo.commission.service.PolicyResolverService;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

public class CommissionApplication {

    public static void main(String[] args) {
        MockDatabase db = new MockDatabase();

        CommissionContext context = buildInputContext();

        PolicyResolverService policyResolverService = new PolicyResolverService();
        List<PolicyConfig> matchedPolicies = policyResolverService.resolvePolicies(
                context,
                db.policies(),
                db.policyAssignments()
        );

        System.out.println("Matched policies:");
        matchedPolicies.forEach(p -> System.out.println("- " + p.policyCode()));

        List<Long> matchedPolicyIds = matchedPolicies.stream()
                .map(PolicyConfig::id)
                .toList();

        List<CommissionRuleConfig> rulesToRun = db.rules().stream()
                .filter(r -> matchedPolicyIds.contains(r.policyId()))
                .sorted(Comparator.comparing(CommissionRuleConfig::priority))
                .toList();

        CommissionCalculationService calculationService = new CommissionCalculationService(db);

        KieServices kieServices = KieServices.Factory.get();
        KieContainer kieContainer = kieServices.getKieClasspathContainer();
        KieSession kieSession = kieContainer.newKieSession("commissionKSession");

        kieSession.setGlobal("calculationService", calculationService);

        kieSession.insert(context);

        for (CommissionRuleConfig rule : rulesToRun) {
            kieSession.insert(rule);
        }

        kieSession.getAgenda().getAgendaGroup("COMMISSION").setFocus();
        kieSession.fireAllRules();
        kieSession.dispose();

        System.out.println();
        System.out.println("Final results:");
        context.getResults().forEach((ruleCode, amount) ->
                System.out.println(ruleCode + " => " + amount)
        );

        BigDecimal agentTotal =
                context.getResults().getOrDefault("PRODUCT_COMMISSION", BigDecimal.ZERO)
                        .add(context.getResults().getOrDefault("KPI_BONUS", BigDecimal.ZERO))
                        .add(context.getResults().getOrDefault("TEAM_BONUS", BigDecimal.ZERO));

        BigDecimal f1Total = context.getResults().getOrDefault("F1_OVERRIDE", BigDecimal.ZERO);
        BigDecimal f2Total = context.getResults().getOrDefault("F2_OVERRIDE", BigDecimal.ZERO);

        System.out.println();
        System.out.println("Agent total = " + agentTotal);
        System.out.println("F1 total = " + f1Total);
        System.out.println("F2 total = " + f2Total);
    }

    private static CommissionContext buildInputContext() {
        CommissionContext context = new CommissionContext();

        context.put("APE", new BigDecimal("100000000"));
        context.put("PRODUCT_CODE", "LIFE_PREMIUM");
        context.put("PRODUCT_GROUP", "LIFE");
        context.put("CHANNEL", "AGENCY");
        context.put("REGION", "HCM");
        context.put("REGION_GROUP", "SOUTH");
        context.put("RANK", "GOLD");
        context.put("RANK_GROUP", "SENIOR");
        context.put("KPI", new BigDecimal("85"));
        context.put("TEAM_APE", new BigDecimal("400000000"));
        context.put("HAS_F1", true);
        context.put("HAS_F2", true);

        return context;
    }
}