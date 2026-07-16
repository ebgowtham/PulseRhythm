package com.pulserhythm.music.entity;

import com.pulserhythm.music.model.SourceType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_tracks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserTrack {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "device_id", nullable = false)
    private String deviceId;

    @Column(name = "emotion_state", nullable = false)
    private String emotionState;

    @Enumerated(EnumType.STRING)
    @Column(name = "source_type", nullable = false)
    private SourceType sourceType;

    @Column(name = "source_uri", nullable = false)
    private String sourceUri;
}
