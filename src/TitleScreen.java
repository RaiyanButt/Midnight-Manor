import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/**
 * Initial title screen for the Midnight Manor game.
 */
public class TitleScreen extends JFrame 
{

    /**
     * Background image shown on the title screen.
     */
    private BufferedImage bg;

    /**
     * Constructs and initializes the title screen window.
     */
    public TitleScreen() 
    {
        setTitle("Midnight Manor");
        setSize(1152, 768);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        try 
        {
            bg = ImageIO.read(new File("src/images/main menu.png"));
        } 
        catch (Exception e) 
        {
            bg = null;
        }

        JLayeredPane layers = new JLayeredPane();
        layers.setPreferredSize(new Dimension(1152, 768));
        setContentPane(layers);

        JPanel bgPanel = new JPanel() 
        {
            @Override
            protected void paintComponent(Graphics g) 
            {
                super.paintComponent(g);

                if (bg != null) 
                {
                    g.drawImage(bg, 0, 0, getWidth(), getHeight(), null);
                } 
                else 
                {
                    g.setColor(Color.BLACK);
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
        bgPanel.setBounds(0, 0, 1152, 768);
        layers.add(bgPanel, Integer.valueOf(0));

        // Invisible "Play" button over the appropriate area on the title image
        JButton playBtn = new JButton();
        playBtn.setOpaque(false);
        playBtn.setContentAreaFilled(false);
        playBtn.setBorderPainted(false);
        playBtn.setFocusPainted(false);
        playBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Adjust bounds to match the clickable "Play" region on the image
        playBtn.setBounds(437, 626, 220, 70);

        playBtn.addActionListener(e -> goToMainMenu());
        layers.add(playBtn, Integer.valueOf(1));
    }

    /**
     * Transitions from the title screen to the main menu.
     * Disposes this window and opens a new MainMenu.
     */
    private void goToMainMenu() 
    {
        this.dispose();
        MainMenu menu = new MainMenu();
        menu.setVisible(true);
    }
}
