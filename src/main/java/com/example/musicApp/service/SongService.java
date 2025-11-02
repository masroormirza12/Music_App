package com.example.musicApp.service;

import com.example.musicApp.entity.Song;
import com.example.musicApp.repository.SongRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@Service
public class SongService {
    @Autowired
    private SongRepository songRepository;

    public Song addSong(Song song) { return songRepository.save(song); }
    public List<Song> listAll() { return songRepository.findAll(); }
    public Optional<Song> findById(Long id) { return songRepository.findById(id); }
    public List<Song> search(String title, String artist, String genre) {
        if (title != null && !title.isEmpty()) return songRepository.findByTitleContainingIgnoreCase(title);
        if (artist != null && !artist.isEmpty()) return songRepository.findByArtistContainingIgnoreCase(artist);
        if (genre != null && !genre.isEmpty()) return songRepository.findByGenreContainingIgnoreCase(genre);
        return songRepository.findAll();
    }
}
