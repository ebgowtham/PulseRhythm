package com.pulserhythm.common.config;

import com.pulserhythm.music.entity.UserTrack;
import com.pulserhythm.music.model.SourceType;
import com.pulserhythm.music.repository.UserTrackRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserTrackRepository userTrackRepository;

    @Override
    public void run(String... args) {
        if (userTrackRepository.count() == 0) {
            log.info("Pre-loading default music preferences into database...");
            
            String defaultDeviceId = "pulse-wearable-01";
            
            List<UserTrack> defaultTracks = List.of(
                UserTrack.builder()
                    .deviceId(defaultDeviceId)
                    .emotionState("CALM_OR_NORMAL")
                    .sourceType(SourceType.YOUTUBE)
                    .sourceUri("https://www.youtube.com/watch?v=5qap5aO4i9A")
                    .build(),
                UserTrack.builder()
                    .deviceId(defaultDeviceId)
                    .emotionState("EXCITED_OR_STRESSED")
                    .sourceType(SourceType.YOUTUBE)
                    .sourceUri("https://www.youtube.com/watch?v=OPf0YbXqDm0")
                    .build(),
                UserTrack.builder()
                    .deviceId(defaultDeviceId)
                    .emotionState("TIRED_OR_FATIGUED")
                    .sourceType(SourceType.YOUTUBE)
                    .sourceUri("https://www.youtube.com/watch?v=W3q8Od5qJio")
                    .build()
            );

            userTrackRepository.saveAll(defaultTracks);
            log.info("Default preferences loaded successfully for device ID: {}", defaultDeviceId);
        }
    }
}
