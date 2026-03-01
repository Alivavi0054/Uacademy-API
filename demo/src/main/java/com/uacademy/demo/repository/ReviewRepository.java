package com.uacademy.demo.repository;

import com.uacademy.demo.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByLessonId(Long lessonId);
    List<Review> findByUserId(Long userId);
}
