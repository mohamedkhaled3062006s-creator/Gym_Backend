package com.example.testGym.Service;

import com.example.testGym.model.Plan;

import java.util.List;

public interface PlanService {
    Plan createPlan(Plan plan);
    List<Plan> getPlans();
    Plan getPlanById(Long id);
}
