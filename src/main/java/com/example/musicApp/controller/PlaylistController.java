package com.example.musicApp.controller;

import com.example.musicApp.entity.Playlist;
import com.example.musicApp.repository.PlaylistRepository;
import com.example.musicApp.service.PlaylistService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;
    @Autowired
    private PlaylistRepository playlistRepository;

    @PostMapping("/playlists")
    public Playlist create(@RequestParam Long userId, @RequestBody Map<String,String> body) {
        String name = body.get("name");
        return playlistService.create(userId, name);
        
    }

    @PostMapping("/playlists/{playlistId}/songs")
    public Object addSong(@PathVariable Long playlistId, @RequestBody Map<String,Long> body) {
        Long songId = body.get("songId");
        return playlistService.addSong(playlistId, songId).orElse((Playlist) Map.of("error","could not add"));
    }

    @DeleteMapping("/playlists/{playlistId}/songs")
    public Object removeSong(@PathVariable Long playlistId, @RequestBody Map<String,Long> body) {
        Long songId = body.get("songId");
        return playlistService.removeSong(playlistId, songId).orElse((Playlist) Map.of("error","could not remove"));
    }

    @GetMapping("/users/{userId}/playlists")
    public List<Playlist> getUserPlaylists(@PathVariable Long userId) {
        return playlistRepository.findByUserId(userId);
    }
}
