package com.pulserhythm.music.service;

import com.pulserhythm.music.dto.MusicPreferenceRequest;
import com.pulserhythm.music.dto.MusicRecommendationResponse;
import com.pulserhythm.music.entity.UserTrack;

public interface MusicService {
    UserTrack savePreference(MusicPreferenceRequest request);
    MusicRecommendationResponse recommendMusic(String deviceId);
}
