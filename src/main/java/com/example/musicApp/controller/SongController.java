package com.example.musicApp.controller;

import com.example.musicApp.entity.Song;
import com.example.musicApp.service.SongService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SongController {

    @Autowired
    private SongService songService;

    @GetMapping("/songs")
    public List<Song> list(@RequestParam(required = false) String title,
                           @RequestParam(required = false) String artist,
                           @RequestParam(required = false) String genre) {
        return songService.search(title, artist, genre);
    }

    @PostMapping("/admin/songs")
    public Song addSong(@RequestBody Song song) {
        return songService.addSong(song);
    }
}
