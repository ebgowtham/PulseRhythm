package com.pulserhythm.music.repository;

import com.pulserhythm.music.entity.UserTrack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserTrackRepository extends JpaRepository<UserTrack, Long> {

    List<UserTrack> findByDeviceIdAndEmotionState(String deviceId, String emotionState);
}
