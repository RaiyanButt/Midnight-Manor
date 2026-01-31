import javax.sound.sampled.*;
import java.io.BufferedInputStream;
import java.io.InputStream;

/**
 * Simple utility for loading and playing background music from a classpath resource.
 * The MusicPlayer loads an audio file from the given resource
 * path and provides methods to play it in a continuous loop or stop it.
 */
public class MusicPlayer 
{

    /**
     * The audio clip used for playback.
     */
    private Clip clip;

    /**
     * Creates a new MusicPlayer and attempts to load an audio resource
     * from the given classpath path.
     *
     * @param resourcePath the classpath path to the audio resource
     */
    public MusicPlayer(String resourcePath) 
    {
        try 
        {
            System.out.println("Loading music: " + resourcePath);
            InputStream rawIn = MusicPlayer.class.getResourceAsStream(resourcePath);

            if (rawIn == null) 
            {
                System.err.println("Music resource not found: " + resourcePath);
                return;
            }

            BufferedInputStream in = new BufferedInputStream(rawIn);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(in);

            clip = AudioSystem.getClip();
            clip.open(audioStream);

            System.out.println("Music loaded OK.");

        } 
        catch (Exception e) 
        {
            System.err.println("Failed to load music: " + resourcePath);
            e.printStackTrace();
        }
    }

    /**
     * Starts playing the loaded audio clip in a continuous loop.
     * If no clip was loaded or if the clip is already playing, this method
     * logs a message and does nothing.
     */
    public void playLoop() 
    {
        if (clip == null) 
        {
            System.err.println("MusicPlayer: clip is null, cannot play.");
            return;
        }
        if (clip.isRunning()) 
        {
            System.out.println("MusicPlayer: already running.");
            return;
        }
        clip.setFramePosition(0);
        clip.loop(Clip.LOOP_CONTINUOUSLY);
        clip.start();
        System.out.println("Music started looping.");
    }

    /**
     * Stops playback of the audio clip if it is currently running.
     */
    public void stop() 
    {
        if (clip != null && clip.isRunning()) 
        {
            clip.stop();
            System.out.println("Music stopped.");
        }
    }
}