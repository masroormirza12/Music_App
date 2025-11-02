package com.example.musicApp.service;

import com.example.musicApp.entity.Playlist;
import com.example.musicApp.entity.Song;
import com.example.musicApp.repository.PlaylistRepository;
import com.example.musicApp.repository.SongRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@Service
public class PlaylistService {
    @Autowired
    private PlaylistRepository playlistRepository;
    @Autowired
    private SongRepository songRepository;

    public Playlist create(Long userId, String name) {
        Playlist p = new Playlist();
        p.setName(name);
        p.setUserId(userId);
        return playlistRepository.save(p);
    }

    public Optional<Playlist> addSong(Long playlistId, Long songId) {
        Optional<Playlist> opt = playlistRepository.findById(playlistId);
        Optional<Song> song = songRepository.findById(songId);
        if (opt.isPresent() && song.isPresent()) {
            Playlist p = opt.get();
            p.getSongs().add(song.get());
            return Optional.of(playlistRepository.save(p));
        }
        return Optional.empty();
    }

    public Optional<Playlist> removeSong(Long playlistId, Long songId) {
        Optional<Playlist> opt = playlistRepository.findById(playlistId);
        if (opt.isPresent()) {
            Playlist p = opt.get();
            p.getSongs().removeIf(s -> s.getId().equals(songId));
            return Optional.of(playlistRepository.save(p));
        }
        return Optional.empty();
    }
}
