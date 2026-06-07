package com.demo.commission.controller;

import com.demo.commission.dto.CommissionCalculateRequest;
import com.demo.commission.dto.CommissionCalculateResponse;
import com.demo.commission.service.CommissionEngineService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/commission")
public class CommissionController {

    private final CommissionEngineService commissionEngineService;

    public CommissionController(CommissionEngineService commissionEngineService) {
        this.commissionEngineService = commissionEngineService;
    }

    @PostMapping("/calculate")
    public CommissionCalculateResponse calculate(@RequestBody CommissionCalculateRequest request) {
        return commissionEngineService.calculate(request);
    }
}