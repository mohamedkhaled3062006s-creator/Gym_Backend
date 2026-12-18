package com.example.testGym.Service;

import com.example.testGym.Repository.MemberRepository;
import com.example.testGym.Repository.PlanRepository;
import com.example.testGym.Repository.SubscriptionRepository;
import com.example.testGym.model.Member;
import com.example.testGym.model.Plan;
import com.example.testGym.model.Status;
import com.example.testGym.model.Subscription;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {
    private final SubscriptionRepository subscriptionRepository;
    private final MemberRepository memberRepository;
    private final PlanRepository planRepository;

    @Override
    public Subscription createSubscription(Subscription subscription) {
        Optional<Member> foundMember = memberRepository.findById(subscription.getMember().getId());
        if (foundMember.isEmpty()) {
            return null;
        }
        Optional<Plan> foundPlan = planRepository.findById(subscription.getPlan().getId());
        if (foundPlan.isEmpty()) {
            return null;
        }
        Member member = foundMember.get();
        Plan plan = foundPlan.get();
        subscription.setMember(member);
        subscription.setPlan(plan);
        subscription.setStatus(Status.ACTIVE);
        subscription.setStartDate(LocalDate.now());
        subscription.setEndDate(LocalDate.now().plusMonths(plan.getDurationMonths()));
        return subscriptionRepository.save(subscription);
    }

    @Override
    public List<Subscription> getSubscriptions() {
        return subscriptionRepository.findAll();
    }

    @Override
    public Subscription getSubscriptionById(Long id) {
        Optional<Subscription> found = subscriptionRepository.findById(id);
        if (found.isEmpty()) {
            return null;
        }
        return found.get();
    }

    @Override
    public Page<Subscription> getSubscriptionsByMemberId(Long memberId, int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return subscriptionRepository.findSubscriptionByMemberId(memberId, pageable);
    }
}
