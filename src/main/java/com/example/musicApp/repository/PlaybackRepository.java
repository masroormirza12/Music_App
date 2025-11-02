package com.example.musicApp.repository;

import com.example.musicApp.entity.Playback;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PlaybackRepository extends JpaRepository<Playback, Long> {
    Optional<Playback> findByUserId(Long userId);
}
