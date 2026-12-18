package com.example.testGym.Service;

import com.example.testGym.model.Subscription;
import org.springframework.data.domain.Page;

import java.util.List;

public interface SubscriptionService {
    Subscription createSubscription(Subscription subscription);
    List<Subscription> getSubscriptions();
    Subscription getSubscriptionById(Long id);
    Page<Subscription> getSubscriptionsByMemberId(Long memberId, int pageNumber, int pageSize);
}
