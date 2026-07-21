# Pulse Rhythm: Tailored Tunes From Heartbeats

An emotion-aware music recommendation engine that processes real-time heart rate data from Bluetooth Low Energy (BLE) smartwatches, classifies the user's emotional state, and automatically plays tailored music preferences.

---

## 🚀 Features

* **Real-Time BLE Ingestion**: Integrates with smartwatches and heart rate straps using the browser's standard **Web Bluetooth API** (GATT Heart Rate Profile).
* **Smartwatch Simulator**: Built-in mock sensor generator to test the application immediately without physical hardware.
* **Sliding Window Emotion Classifier**:
  * Retrieves heart rate logs over the last 60 seconds.
  * Computes the average BPM and compares it against standard baseline rules (Excited, Calm, Tired).
  * Automatically falls back to a baseline of 75 BPM (`CALM_OR_NORMAL`) if no sensor readings are active.
* **Bring-Your-Own-Music Preference Mapping**: Allows mapping personal YouTube video links or local file paths to emotional states.
* **Embedded Auto-Player**: Integrates an embedded YouTube player and HTML5 audio player.
* **Deviation Transition Control**: Polls for recommendations and changes tracks only when a high deviation (emotion state shift) occurs, preventing song interruption while keeping the vibe in sync.
* **Automatic Database Seeding**: Pre-loads default track selections on startup for a zero-configuration demo.

---

## 🛠️ Technology Stack

* **Language**: Java 21
* **Build Tool**: Maven
* **Framework**: Spring Boot 3.3.1 (Spring Web, Spring Data JPA)
* **Database**: In-memory H2 Database (zero-config, scalable to PostgreSQL/MySQL via JPA)
* **Frontend**: Vanilla HTML5, CSS3 (Modern dark-theme layout), and native ES6 JavaScript

---

## 📂 Project Structure

```
pulserhythm-api
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── pulserhythm
│   │   │           ├── PulseRhythmApplication.java   # App entry point
│   │   │           ├── biometrics                    # Logs heart rate readings
│   │   │           ├── classifier                    # Analyzes BPM and classifies emotions
│   │   │           ├── music                         # Registers and recommends tracks
│   │   │           └── common                        # Configurations & global exception handling
│   │   └── resources
│   │       ├── static                                # Frontend client dashboard
│   │       │   ├── css/style.css
│   │       │   ├── js/app.js
│   │       │   └── index.html
│   │       └── application.properties                # Spring application configs
└── pom.xml                                           # Maven dependencies
```

---

## 🎮 How to Run and Test

### Prerequisites
* Java Development Kit (JDK) 21
* Apache Maven (or run via IDE like IntelliJ/Eclipse)

### 1. Build and Run the Application
From the root folder, execute:
```bash
# Compile and package the application
mvn clean install

# Run the Spring Boot server
mvn spring-boot:run
```

### 2. Access the Application
* **Interactive Client Dashboard**: Open `http://localhost:8080/` in Chrome or Edge (Web Bluetooth requires a Chromium-based browser).
* **Database Console**: Open `http://localhost:8080/h2-console`
  * JDBC URL: `jdbc:h2:mem:pulserhythmdb`
  * Username: `sa`
  * Password: *(leave empty)*

---

## 📡 API Endpoints

### 1. Biometrics
* **POST `/api/biometrics/log`**: Log current heart rate.
  ```json
  {
    "deviceId": "pulse-wearable-01",
    "bpm": 110
  }
  ```

### 2. Track Preferences
* **POST `/api/music/preferences`**: Map a song link to an emotional state.
  ```json
  {
    "deviceId": "pulse-wearable-01",
    "emotionState": "EXCITED_OR_STRESSED",
    "sourceType": "YOUTUBE",
    "sourceUri": "https://www.youtube.com/watch?v=OPf0YbXqDm0"
  }
  ```

### 3. Recommendation
* **GET `/api/music/recommend/{deviceId}`**: Fetches the classified emotional state and returns a matching song recommendation.
  ```json
  {
    "deviceId": "pulse-wearable-01",
    "detectedEmotion": "EXCITED_OR_STRESSED",
    "sourceType": "YOUTUBE",
    "sourceUri": "https://www.youtube.com/watch?v=OPf0YbXqDm0"
  }
  ```
