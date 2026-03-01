package com.uacademy.demo.controller;

import com.uacademy.demo.entity.Favorite;
import com.uacademy.demo.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> addFavorite(@RequestBody Map<String, Object> request,
                                                            @RequestHeader("X-User-ID") Long userId) {
        Long lessonId = ((Number) request.get("lessonId")).longValue();
        Favorite favorite = favoriteService.addFavorite(lessonId, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "id", favorite.getId(),
                "lessonId", favorite.getLesson().getId(),
                "userId", favorite.getUser().getId(),
                "message", "Added to favorites"
        ));
    }

    @GetMapping
    public ResponseEntity<List<Favorite>> getMyFavorites(@RequestHeader("X-User-ID") Long userId) {
        List<Favorite> favorites = favoriteService.getMyFavorites(userId);
        return ResponseEntity.ok(favorites);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> removeFavorite(@PathVariable Long id, @RequestHeader("X-User-ID") Long userId) {
        favoriteService.removeFavorite(id, userId);
        return ResponseEntity.ok("{\"message\":\"Removed from favorites\"}");
    }
}
