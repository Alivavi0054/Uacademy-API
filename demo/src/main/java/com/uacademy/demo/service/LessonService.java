package com.uacademy.demo.service;

import com.uacademy.demo.entity.Lesson;
import com.uacademy.demo.entity.Playlist;
import com.uacademy.demo.repository.LessonRepository;
import com.uacademy.demo.repository.PlaylistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class LessonService {

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private PlaylistRepository playlistRepository;

    public Lesson createLesson(String title, String description, String videoLink, Long playlistId) {
        Optional<Playlist> playlistOptional = playlistRepository.findById(playlistId);
        if (playlistOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Playlist not found");
        }

        Lesson lesson = new Lesson(title, description, playlistOptional.get());
        lesson.setVideoLink(videoLink);
        return lessonRepository.save(lesson);
    }

    public List<Lesson> getLessonsByPlaylist(Long playlistId) {
        return lessonRepository.findByPlaylistId(playlistId);
    }

    public Lesson getLessonById(Long id) {
        return lessonRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found"));
    }

    public void updateLesson(Long id, String title, String description, String videoLink) {
        Lesson lesson = getLessonById(id);
        lesson.setTitle(title);
        lesson.setDescription(description);
        lesson.setVideoLink(videoLink);
        lessonRepository.save(lesson);
    }

    public void deleteLesson(Long id) {
        if (!lessonRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found");
        }
        lessonRepository.deleteById(id);
    }
}
