package com.uacademy.demo.controller;

import com.uacademy.demo.entity.Lesson;
import com.uacademy.demo.service.LessonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/lessons")
public class LessonController {

    @Autowired
    private LessonService lessonService;

    @PostMapping
    public ResponseEntity<Lesson> addLesson(@RequestBody Map<String, Object> request) {
        String title = (String) request.get("title");
        String description = (String) request.get("description");
        String videoLink = (String) request.get("videoLink");
        Long playlistId = ((Number) request.get("playlistId")).longValue();

        Lesson lesson = lessonService.createLesson(title, description, videoLink, playlistId);
        return ResponseEntity.status(HttpStatus.CREATED).body(lesson);
    }

    @GetMapping
    public ResponseEntity<List<Lesson>> getLessonsByPlaylist(@RequestParam Long playlistId) {
        List<Lesson> lessons = lessonService.getLessonsByPlaylist(playlistId);
        return ResponseEntity.ok(lessons);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lesson> getLessonById(@PathVariable Long id) {
        Lesson lesson = lessonService.getLessonById(id);
        return ResponseEntity.ok(lesson);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateLesson(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        String title = (String) request.get("title");
        String description = (String) request.get("description");
        String videoLink = (String) request.get("videoLink");

        lessonService.updateLesson(id, title, description, videoLink);
        return ResponseEntity.ok("{\"message\":\"Lesson updated successfully\"}");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLesson(@PathVariable Long id) {
        lessonService.deleteLesson(id);
        return ResponseEntity.ok("{\"message\":\"Lesson deleted successfully\"}");
    }
}
