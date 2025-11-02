package com.example.musicApp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;
import java.util.HashSet;

@Entity
@Table(name = "playlist")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Playlist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Long userId;

    @ManyToMany
    @JoinTable(name = "playlist_songs",
      joinColumns = @JoinColumn(name="playlist_id"),
      inverseJoinColumns = @JoinColumn(name="song_id"))
    private Set<Song> songs = new HashSet<>();
}
