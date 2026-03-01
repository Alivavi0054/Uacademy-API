package com.uacademy.demo.controller;

import com.uacademy.demo.entity.Subscription;
import com.uacademy.demo.service.SubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    @Autowired
    private SubscriptionService subscriptionService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> createSubscription(@RequestBody Map<String, Object> request,
                                                                    @RequestHeader("X-User-ID") Long userId) {
        LocalDateTime startDate = LocalDateTime.parse((String) request.get("startDate"));
        LocalDateTime endDate = LocalDateTime.parse((String) request.get("endDate"));

        Subscription subscription = subscriptionService.createSubscription(startDate, endDate, userId);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "id", subscription.getId(),
                "startDate", subscription.getStartDate(),
                "endDate", subscription.getEndDate(),
                "message", "Subscription created"
        ));
    }

    @GetMapping
    public ResponseEntity<List<Subscription>> getMySubscriptions(@RequestHeader("X-User-ID") Long userId) {
        List<Subscription> subscriptions = subscriptionService.getMySubscriptions(userId);
        return ResponseEntity.ok(subscriptions);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSubscription(@PathVariable Long id, @RequestHeader("X-User-ID") Long userId) {
        subscriptionService.deleteSubscription(id, userId);
        return ResponseEntity.ok("{\"message\":\"Subscription deleted successfully\"}");
    }
}
