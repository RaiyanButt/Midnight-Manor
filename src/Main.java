import javax.swing.SwingUtilities;

/**
 * Entry point for the Midnight Manor game application.
 * <p>
 * Launches the Swing UI by showing the {@link TitleScreen} on the
 * Event Dispatch Thread (EDT).
 */
public class Main 
{
    /**
     * Application entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(() -> 
        {
            TitleScreen t = new TitleScreen();
            t.setVisible(true);
        });
    }
}
