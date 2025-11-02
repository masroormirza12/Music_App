package com.example.musicApp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "playback")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Playback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long currentSongId;
    private String state; // PLAYING, PAUSED, STOPPED
}
