package com.uacademy.demo.controller;

import com.uacademy.demo.dto.PlaylistRequest;
import com.uacademy.demo.entity.Playlist;
import com.uacademy.demo.service.PlaylistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    @PostMapping
    public ResponseEntity<Playlist> createPlaylist(@RequestBody PlaylistRequest request, 
                                                     @RequestHeader("X-User-ID") Long userId) {
        Playlist playlist = playlistService.createPlaylist(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(playlist);
    }

    @GetMapping
    public ResponseEntity<List<Playlist>> getAllPlaylists(@RequestParam(required = false) Long categoryId) {
        List<Playlist> playlists;
        if (categoryId != null) {
            playlists = playlistService.getPlaylistsByCategory(categoryId);
        } else {
            playlists = playlistService.getAllPlaylists();
        }
        return ResponseEntity.ok(playlists);
    }

    @GetMapping("/mine")
    public ResponseEntity<List<Playlist>> getMyPlaylists(@RequestHeader("X-User-ID") Long userId) {
        List<Playlist> playlists = playlistService.getMyPlaylists(userId);
        return ResponseEntity.ok(playlists);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Playlist> getPlaylistById(@PathVariable Long id) {
        Playlist playlist = playlistService.getPlaylistById(id);
        return ResponseEntity.ok(playlist);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updatePlaylist(@PathVariable Long id, @RequestBody PlaylistRequest request,
                                                  @RequestHeader("X-User-ID") Long userId) {
        playlistService.updatePlaylist(id, request, userId);
        return ResponseEntity.ok("{\"message\":\"Playlist updated successfully\"}");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePlaylist(@PathVariable Long id, @RequestHeader("X-User-ID") Long userId) {
        playlistService.deletePlaylist(id, userId);
        return ResponseEntity.ok("{\"message\":\"Playlist deleted successfully\"}");
    }
}
