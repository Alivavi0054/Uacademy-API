package com.uacademy.demo.service;

import com.uacademy.demo.dto.PlaylistRequest;
import com.uacademy.demo.entity.Category;
import com.uacademy.demo.entity.Playlist;
import com.uacademy.demo.entity.User;
import com.uacademy.demo.repository.CategoryRepository;
import com.uacademy.demo.repository.PlaylistRepository;
import com.uacademy.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class PlaylistService {

    @Autowired
    private PlaylistRepository playlistRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public Playlist createPlaylist(PlaylistRequest request, Long teacherId) {
        // Validation
        if (request.getTitle() == null || request.getTitle().length() < 2 || request.getTitle().length() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Title must be between 2 and 100 characters");
        }

        if (request.getDescription() == null || request.getDescription().length() > 1000) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Description is required and max 1000 characters");
        }

        if (request.getPrice() == null || request.getPrice() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Price must be >= 0");
        }

        Optional<User> teacherOptional = userRepository.findById(teacherId);
        if (teacherOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Teacher not found");
        }

        Optional<Category> categoryOptional = categoryRepository.findById(request.getCategoryId());
        if (categoryOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
        }

        Playlist playlist = new Playlist(
                request.getTitle(),
                request.getDescription(),
                request.getPrice(),
                teacherOptional.get(),
                categoryOptional.get()
        );

        return playlistRepository.save(playlist);
    }

    public List<Playlist> getAllPlaylists() {
        return playlistRepository.findAll();
    }

    public List<Playlist> getPlaylistsByCategory(Long categoryId) {
        return playlistRepository.findByCategoryId(categoryId);
    }

    public List<Playlist> getMyPlaylists(Long userId) {
        return playlistRepository.findByTeacherId(userId);
    }

    public Playlist getPlaylistById(Long id) {
        return playlistRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Playlist not found"));
    }

    public void updatePlaylist(Long id, PlaylistRequest request, Long teacherId) {
        Playlist playlist = getPlaylistById(id);

        if (!playlist.getTeacher().getId().equals(teacherId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only update your own playlists");
        }

        playlist.setTitle(request.getTitle());
        playlist.setDescription(request.getDescription());
        playlist.setPrice(request.getPrice());

        Optional<Category> categoryOptional = categoryRepository.findById(request.getCategoryId());
        if (categoryOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
        }

        playlist.setCategory(categoryOptional.get());
        playlistRepository.save(playlist);
    }

    public void deletePlaylist(Long id, Long teacherId) {
        Playlist playlist = getPlaylistById(id);

        if (!playlist.getTeacher().getId().equals(teacherId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only delete your own playlists");
        }

        playlistRepository.deleteById(id);
    }
}
