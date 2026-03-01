package com.uacademy.demo.controller;

import com.uacademy.demo.entity.Payment;
import com.uacademy.demo.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> purchasePlaylist(@RequestBody Map<String, Object> request,
                                                                 @RequestHeader("X-User-ID") Long userId) {
        Long playlistId = ((Number) request.get("playlistId")).longValue();
        Payment payment = paymentService.purchasePlaylist(playlistId, userId);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "message", "Playlist purchased successfully",
                "balance", payment.getUser().getBalance(),
                "paymentId", payment.getId()
        ));
    }

    @GetMapping("/history")
    public ResponseEntity<List<Payment>> getPaymentHistory(@RequestHeader("X-User-ID") Long userId) {
        List<Payment> payments = paymentService.getPaymentHistory(userId);
        return ResponseEntity.ok(payments);
    }
}
