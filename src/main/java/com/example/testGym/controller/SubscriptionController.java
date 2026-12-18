package com.example.testGym.controller;

import com.example.testGym.Service.SubscriptionService;
import com.example.testGym.model.Subscription;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subscription")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class SubscriptionController {
    private final SubscriptionService subscriptionService;

    @PostMapping("/create")
    public Subscription createSubscription(@RequestBody Subscription subscription) {
        return subscriptionService.createSubscription(subscription);
    }

    @GetMapping("/get-subscriptions")
    public List<Subscription> getSubscriptions() {
        return subscriptionService.getSubscriptions();
    }

    @GetMapping("/get-subscription-by-id/{id}")
    public Subscription getSubscriptionById(@PathVariable Long id) {
        return subscriptionService.getSubscriptionById(id);
    }

    @GetMapping("/get-member-subscriptions/{memberId}")
    public Page<Subscription> getSubscriptionsByMemberId(@PathVariable Long memberId,
                                                         @RequestParam(defaultValue = "0") int pageNumber,
                                                         @RequestParam(defaultValue = "12") int pageSize) {
        return subscriptionService.getSubscriptionsByMemberId(memberId, pageNumber, pageSize);
    }
}
