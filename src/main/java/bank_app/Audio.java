package bank_app;

import javax.sound.sampled.*;

import java.io.File;
import java.io.IOException;

public class Audio {
    private String audioFileName;

    public Audio(String audioFileName) {
        this.audioFileName = audioFileName;
    }

    public void playAudio() {
        new Thread(() -> {
            File audioFile = new File(audioFileName);
            if (!audioFile.exists()) {
                System.err.println("Error: File does not exist or the path is incorrect.");
                return;
            }
            try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile)) {
                // Create a new thread to play the audio
                
                try {
                    AudioFormat format = audioStream.getFormat();
                    DataLine.Info info = new DataLine.Info(Clip.class, format);
                    Clip audioClip = (Clip) AudioSystem.getLine(info);
                    audioClip.open(audioStream);
                    audioClip.start();
                    Thread.sleep((audioClip.getMicrosecondLength() / 1000) + 1000);
                    audioClip.close();
                } catch (LineUnavailableException | IOException | InterruptedException  e) {
                    e.printStackTrace();
                }
            
            } catch (UnsupportedAudioFileException | IOException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
