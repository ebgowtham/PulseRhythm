// Default Device ID used to identify this watch
const deviceId = "pulse-wearable-01";
let currentSongUri = "";

// 1. Send heart rate telemetry (BPM) to the Spring Boot REST API
async function sendBpmToServer(bpm) {
    try {
        await fetch("/api/biometrics/log", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ deviceId: deviceId, bpm: bpm })
        });
        document.getElementById("liveBpm").innerText = bpm;
    } catch (err) {
        console.error("Error sending heart rate:", err);
    }
}

// 2. Connect to Bluetooth Smartwatch using browser Web Bluetooth GATT services
async function connectWatch() {
    try {
        document.getElementById("connectionStatus").innerText = "Status: Scanning...";
        
        // Scan for devices with standard BLE Heart Rate Service
        let device = await navigator.bluetooth.requestDevice({
            filters: [{ services: ['heart_rate'] }]
        });

        document.getElementById("connectionStatus").innerText = "Status: Connecting...";
        
        let server = await device.gatt.connect();
        let service = await server.getPrimaryService('heart_rate');
        let characteristic = await service.getCharacteristic('heart_rate_measurement');
        
        // Listen to notifications broadcasted by the watch
        await characteristic.startNotifications();
        document.getElementById("connectionStatus").innerText = "Status: Connected (" + device.name + ")";
        
        characteristic.addEventListener('characteristicvaluechanged', (event) => {
            let value = event.target.value;
            let bpm = value.getUint8(1); // Read standard heart rate byte
            sendBpmToServer(bpm);
        });
    } catch (error) {
        document.getElementById("connectionStatus").innerText = "Status: Connection Failed";
        console.error("Bluetooth connection failed:", error);
    }
}

// 3. Poll recommendation from server and play music inside the iframe
async function getSongRecommendation() {
    try {
        let response = await fetch(`/api/music/recommend/${deviceId}`);
        if (response.ok) {
            let song = await response.json();
            
            // Show the classified emotion on screen
            document.getElementById("detectedEmotion").innerText = song.detectedEmotion.replace(/_/g, ' ');

            // If the song is new, update the iframe player source
            if (currentSongUri !== song.sourceUri) {
                currentSongUri = song.sourceUri;
                let embedId = getYouTubeVideoId(song.sourceUri);
                if (embedId) {
                    document.getElementById("playerFrame").src = `https://www.youtube.com/embed/${embedId}?autoplay=1`;
                }
            }
        }
    } catch (err) {
        console.error("Error getting recommendation:", err);
    }
}

// Extract standard 11-char video ID from a YouTube link
function getYouTubeVideoId(url) {
    if (!url) return null;
    try {
        let urlObj = new URL(url);
        if (urlObj.hostname === 'youtu.be') {
            return urlObj.pathname.substring(1);
        } else {
            return urlObj.searchParams.get('v') || url.trim();
        }
    } catch (e) {
        return url.trim();
    }
}

// 4. Save custom music preferences using the form
async function savePreference(event) {
    event.preventDefault();
    let emotion = document.getElementById("prefEmotion").value;
    let url = document.getElementById("prefUri").value.trim();

    try {
        let response = await fetch("/api/music/preferences", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({
                deviceId: deviceId,
                emotionState: emotion,
                sourceType: "YOUTUBE",
                sourceUri: url
            })
        });

        if (response.ok) {
            document.getElementById("prefStatus").innerText = "Saved successfully!";
            document.getElementById("prefUri").value = "";
            getSongRecommendation(); // Trigger immediate update
        } else {
            document.getElementById("prefStatus").innerText = "Failed to save preference.";
        }
    } catch (err) {
        document.getElementById("prefStatus").innerText = "Connection error.";
    }
}

// Check for recommendations every 4 seconds
setInterval(getSongRecommendation, 4000);
