package com.example.testGym.Service;

import com.example.testGym.Repository.PlanRepository;
import com.example.testGym.model.Plan;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PlanServiceImpl implements PlanService {
    private final PlanRepository planRepository;

    @Override
    public Plan createPlan(Plan plan) {
        return planRepository.save(plan);
    }

    @Override
    public List<Plan> getPlans() {
        return planRepository.findAll();
    }

    @Override
    public Plan getPlanById(Long id) {
        Optional<Plan> found = planRepository.findById(id);
        if (found.isEmpty()) {
            return null;
        }
        return found.get();
    }
}
