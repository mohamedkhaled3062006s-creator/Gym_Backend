package com.example.testGym.Repository;

import com.example.testGym.model.Subscription;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriptionRepository extends JpaRepository<Subscription,Long> {
    Page<Subscription> findSubscriptionByMemberId(Long memberId, Pageable pageable);
}
