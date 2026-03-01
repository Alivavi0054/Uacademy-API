package com.uacademy.demo.repository;

import com.uacademy.demo.entity.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    List<Playlist> findByTeacherId(Long teacherId);
    List<Playlist> findByCategoryId(Long categoryId);
}
