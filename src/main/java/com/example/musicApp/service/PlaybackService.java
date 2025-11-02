package com.example.musicApp.service;

import com.example.musicApp.entity.Playback;
import com.example.musicApp.entity.Song;
import com.example.musicApp.repository.PlaybackRepository;
import com.example.musicApp.repository.SongRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@Service
public class PlaybackService {
    @Autowired
    private PlaybackRepository playbackRepository;
    @Autowired
    private SongRepository songRepository;

    public void playSong(Long userId, Long songId) {
        Playback p = playbackRepository.findByUserId(userId).orElse(new Playback());
        p.setUserId(userId);
        p.setCurrentSongId(songId);
        p.setState("PLAYING");
        playbackRepository.save(p);
    }

    public void pauseSong(Long userId) { updateState(userId, "PAUSED"); }
    public void resumeSong(Long userId) { updateState(userId, "PLAYING"); }
    public void stopSong(Long userId) { updateState(userId, "STOPPED"); }

    public Optional<Song> getCurrentSong(Long userId) {
        return playbackRepository.findByUserId(userId)
                .filter(p -> !"STOPPED".equals(p.getState()))
                .flatMap(p -> songRepository.findById(p.getCurrentSongId()));
    }

    private void updateState(Long userId, String state) {
        Playback p = playbackRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("No playback state for user"));
        p.setState(state);
        playbackRepository.save(p);
    }
}
