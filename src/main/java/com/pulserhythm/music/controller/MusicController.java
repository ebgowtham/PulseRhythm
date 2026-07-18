package com.pulserhythm.music.controller;

import com.pulserhythm.music.dto.MusicPreferenceRequest;
import com.pulserhythm.music.dto.MusicRecommendationResponse;
import com.pulserhythm.music.entity.UserTrack;
import com.pulserhythm.music.service.MusicService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/music")
@RequiredArgsConstructor
public class MusicController {

    private final MusicService musicService;

    @PostMapping("/preferences")
    public ResponseEntity<UserTrack> savePreference(@RequestBody MusicPreferenceRequest request) {
        UserTrack saved = musicService.savePreference(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/recommend/{deviceId}")
    public ResponseEntity<MusicRecommendationResponse> recommendMusic(@PathVariable String deviceId) {
        MusicRecommendationResponse response = musicService.recommendMusic(deviceId);
        return ResponseEntity.ok(response);
    }
}
