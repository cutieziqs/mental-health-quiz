/**
 * Handles audio playback functionality for the application
 * Provides static methods to play and stop audio clips with loop capability
 * Creator： Yap Sin Er
 * Tester： Chemmyline
 */
import java.io.File;
import java.io.IOException;
import javax.sound.sampled.*;

/**
 * Plays an audio file from the specified path
 * Automatically stops any currently playing audio before starting new playback
 * Supports continuous looping of the audio clip
 */
     
public class AudioSONG {
    private static Clip song;
    public static void playAudio(String audioFilePath) {
        try {
            File audioFile = new File(audioFilePath);
            // Check if file exists
            if (!audioFile.exists()) {
                System.err.println("Audio SONG is Missing: " + audioFile.getAbsolutePath());
                return;
            }
            // Stop and clean up previous audio if playing
            if (song != null && song.isRunning()) {
                song.stop();
                song.close();
            }
            // Load and play new audio
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            song = AudioSystem.getClip();
            song.open(audioStream);
            song.loop(Clip.LOOP_CONTINUOUSLY);
            song.start();

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("AudioHelper encounter error code SONG : " + audioFilePath);
            e.printStackTrace();
        }
    }
    //Stops the currently playing audio and releases system resources
    public static void stopAudio() {
        if (song != null && song.isRunning()) {
            song.stop();
            song.close();
        }
    }
}
