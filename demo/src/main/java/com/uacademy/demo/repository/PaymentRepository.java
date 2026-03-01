package com.uacademy.demo.repository;

import com.uacademy.demo.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByUserId(Long userId);
    boolean existsByUserIdAndPlaylistId(Long userId, Long playlistId);
}
