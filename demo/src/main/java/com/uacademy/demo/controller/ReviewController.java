package com.uacademy.demo.controller;

import com.uacademy.demo.entity.Review;
import com.uacademy.demo.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping
    public ResponseEntity<Review> addReview(@RequestBody Map<String, Object> request,
                                             @RequestHeader("X-User-ID") Long userId) {
        String comment = (String) request.get("comment");
        Integer rating = ((Number) request.get("rating")).intValue();
        Long lessonId = ((Number) request.get("lessonId")).longValue();

        Review review = reviewService.addReview(comment, rating, lessonId, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(review);
    }

    @GetMapping
    public ResponseEntity<List<Review>> getReviewsByLesson(@RequestParam Long lessonId) {
        List<Review> reviews = reviewService.getReviewsByLesson(lessonId);
        return ResponseEntity.ok(reviews);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateReview(@PathVariable Long id, @RequestBody Map<String, Object> request,
                                                @RequestHeader("X-User-ID") Long userId) {
        String comment = (String) request.get("comment");
        Integer rating = ((Number) request.get("rating")).intValue();

        reviewService.updateReview(id, comment, rating, userId);
        return ResponseEntity.ok("{\"message\":\"Review updated successfully\"}");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReview(@PathVariable Long id, @RequestHeader("X-User-ID") Long userId) {
        reviewService.deleteReview(id, userId);
        return ResponseEntity.ok("{\"message\":\"Review deleted successfully\"}");
    }
}
