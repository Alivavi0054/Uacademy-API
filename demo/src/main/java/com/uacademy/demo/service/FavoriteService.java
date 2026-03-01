package com.uacademy.demo.service;

import com.uacademy.demo.entity.Favorite;
import com.uacademy.demo.entity.Lesson;
import com.uacademy.demo.entity.User;
import com.uacademy.demo.repository.FavoriteRepository;
import com.uacademy.demo.repository.LessonRepository;
import com.uacademy.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteRepository favoriteRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private UserRepository userRepository;

    public Favorite addFavorite(Long lessonId, Long userId) {
        Optional<Lesson> lessonOptional = lessonRepository.findById(lessonId);
        if (lessonOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found");
        }

        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        if (favoriteRepository.existsByUserIdAndLessonId(userId, lessonId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This lesson is already in your favorites");
        }

        Favorite favorite = new Favorite(lessonOptional.get(), userOptional.get());
        return favoriteRepository.save(favorite);
    }

    public List<Favorite> getMyFavorites(Long userId) {
        return favoriteRepository.findByUserId(userId);
    }

    public void removeFavorite(Long id, Long userId) {
        Optional<Favorite> favoriteOptional = favoriteRepository.findById(id);
        if (favoriteOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Favorite not found");
        }

        Favorite favorite = favoriteOptional.get();
        if (!favorite.getUser().getId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only remove your own favorites");
        }

        favoriteRepository.deleteById(id);
    }
}
