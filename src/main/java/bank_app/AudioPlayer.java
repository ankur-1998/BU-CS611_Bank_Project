package bank_app;

import java.util.HashMap;

public class AudioPlayer {
    private HashMap<String, Audio> audioMap;

    public AudioPlayer() {
        audioMap = new HashMap<>();
        // Add mappings to known audio files
        audioMap.put("start", new Audio(Constants.START_AUDIO_FILE_PATH));
    }

    public void playAudio(String audioIdentifier) {
        Audio audio = audioMap.get(audioIdentifier);
        if (audio != null) {
            audio.playAudio();
        } else {
            System.out.println("Audio file not found for identifier: " + audioIdentifier);
        }
    }

    public void addAudio(String audioIdentifier, String audioFileName) {
        audioMap.put(audioIdentifier, new Audio(audioFileName));
    }

    public void removeAudio(String audioIdentifier) {
        audioMap.remove(audioIdentifier);
    }
}
