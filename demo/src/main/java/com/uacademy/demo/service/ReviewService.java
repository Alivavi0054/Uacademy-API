package com.uacademy.demo.service;

import com.uacademy.demo.entity.Lesson;
import com.uacademy.demo.entity.Review;
import com.uacademy.demo.entity.User;
import com.uacademy.demo.repository.LessonRepository;
import com.uacademy.demo.repository.ReviewRepository;
import com.uacademy.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private UserRepository userRepository;

    public Review addReview(String comment, Integer rating, Long lessonId, Long userId) {
        Optional<Lesson> lessonOptional = lessonRepository.findById(lessonId);
        if (lessonOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found");
        }

        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        Review review = new Review(comment, rating, lessonOptional.get(), userOptional.get());
        Review savedReview = reviewRepository.save(review);

        // Update lesson rating
        updateLessonRating(lessonOptional.get());

        return savedReview;
    }

    public List<Review> getReviewsByLesson(Long lessonId) {
        return reviewRepository.findByLessonId(lessonId);
    }

    public void updateReview(Long id, String comment, Integer rating, Long userId) {
        Optional<Review> reviewOptional = reviewRepository.findById(id);
        if (reviewOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Review not found");
        }

        Review review = reviewOptional.get();
        if (!review.getUser().getId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only update your own reviews");
        }

        review.setComment(comment);
        review.setRating(rating);
        reviewRepository.save(review);

        // Update lesson rating
        updateLessonRating(review.getLesson());
    }

    public void deleteReview(Long id, Long userId) {
        Optional<Review> reviewOptional = reviewRepository.findById(id);
        if (reviewOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Review not found");
        }

        Review review = reviewOptional.get();
        if (!review.getUser().getId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only delete your own reviews");
        }

        Lesson lesson = review.getLesson();
        reviewRepository.deleteById(id);

        // Update lesson rating
        updateLessonRating(lesson);
    }

    private void updateLessonRating(Lesson lesson) {
        List<Review> reviews = reviewRepository.findByLessonId(lesson.getId());
        
        if (reviews.isEmpty()) {
            lesson.setAverageRating(0.0);
            lesson.setTotalReviews(0);
        } else {
            double averageRating = reviews.stream()
                    .mapToDouble(Review::getRating)
                    .average()
                    .orElse(0.0);
            lesson.setAverageRating(Math.round(averageRating * 100.0) / 100.0);
            lesson.setTotalReviews(reviews.size());
        }

        lessonRepository.save(lesson);
    }
}
