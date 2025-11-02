package com.example.musicApp.controller;

import com.example.musicApp.entity.Song;
import com.example.musicApp.service.PlaybackService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@RestController
@RequestMapping("/api/playback")
public class PlaybackController {

    @Autowired
    private PlaybackService playbackService;

    @PostMapping("/play/{songId}")
    public String play(@PathVariable Long songId, @RequestParam Long userId) {
        playbackService.playSong(userId, songId);
        return "playing";
    }

    @PostMapping("/pause")
    public String pause(@RequestParam Long userId) {
        playbackService.pauseSong(userId);
        return "paused";
    }

    @PostMapping("/resume")
    public String resume(@RequestParam Long userId) {
        playbackService.resumeSong(userId);
        return "resumed";
    }

    @PostMapping("/stop")
    public String stop(@RequestParam Long userId) {
        playbackService.stopSong(userId);
        return "stopped";
    }

    @GetMapping("/current")
    public Object current(@RequestParam Long userId) {
        Optional<Song> s = playbackService.getCurrentSong(userId);
        return s.orElse((Song) new Object());
    }
}
