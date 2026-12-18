package com.example.testGym.controller;

import com.example.testGym.Service.PlanService;
import com.example.testGym.model.Plan;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plan")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PlanController {
    private final PlanService planService;

    @PostMapping("/create")
    public Plan createPlan(@RequestBody Plan plan) {
        return planService.createPlan(plan);
    }

    @GetMapping("/get-plans")
    public List<Plan> getPlans() {
        return planService.getPlans();
    }

    @GetMapping("/get-plan-by-id/{id}")
    public Plan getPlanById(@PathVariable Long id) {
        return planService.getPlanById(id);
    }
}
