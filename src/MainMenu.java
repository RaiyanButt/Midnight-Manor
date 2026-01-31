import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/**
 * Main menu window for the Midnight Manor game.
 * Displays the background image and a set of menu buttons for starting
 * the game, loading a game, opening settings, or exiting the application.
 */
public class MainMenu extends JFrame 
{

    /**
     * Background image displayed behind the menu buttons.
     */
    private BufferedImage background;

    /**
     * Constructs and initializes the main menu window.
     * Sets up the window properties, loads the background image, and
     * creates the layered layout for the background and menu buttons.
     */
    public MainMenu() 
    {
        setTitle("Midnight Manor");
        setSize(1152, 768);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // load background image
        try 
        {
            background = ImageIO.read(new File("src/images/background.png"));
        } 
        catch (Exception e) 
        {
            System.out.println("Failed to load title screen image");
            background = null;
        }

        // layered pane for background + buttons
        JLayeredPane layers = new JLayeredPane();
        layers.setPreferredSize(new Dimension(1152, 768));
        setContentPane(layers);

        // background panel
        JPanel bgPanel = new JPanel() 
        {
            @Override
            protected void paintComponent(Graphics g) 
            {
                super.paintComponent(g);
                if (background != null) 
                {
                    g.drawImage(background, 0, 0, getWidth(), getHeight(), null);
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

        // ---- BUTTON PANEL ----
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false); // transparent
        buttonPanel.setLayout(new GridLayout(4, 1, 20, 20));

        JButton btnStart = createMenuButton("START GAME", this::startGame);
        JButton btnLoad  = createMenuButton("LOAD GAME", this::loadGame);
        JButton btnSettings = createMenuButton("SETTINGS", this::settings);
        JButton btnExit = createMenuButton("EXIT", e -> System.exit(0));

        buttonPanel.add(btnStart);
        buttonPanel.add(btnLoad);
        buttonPanel.add(btnSettings);
        buttonPanel.add(btnExit);

        buttonPanel.setBounds(450, 250, 250, 300);  // adjust to taste
        layers.add(buttonPanel, Integer.valueOf(1));
    }

    /**
     * Creates a styled menu button with the given label and action handler.
     *
     * @param text    the text to display on the button
     * @param handler a consumer that handles the button's {@link ActionEvent}
     * @return the configured JButton
     */
    private JButton createMenuButton(String text, java.util.function.Consumer<ActionEvent> handler) 
    {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Monospaced", Font.BOLD, 20));
        btn.setFocusPainted(false);
        btn.setForeground(Color.BLACK);
        btn.setBackground(new Color(0, 0, 40));
        btn.setOpaque(true);

        btn.addActionListener(e -> handler.accept(e));
        return btn;
    }

    /**
     * Starts a new game when the "START GAME" button is pressed.
     * Loads GameData from JSON, builds the Game using
     * GameFactory}, creates the RuleEngine and GameController,
     * then opens the GameWindow and closes the main menu.
     *
     * @param e the action event triggered by the button
     */
    private void startGame(ActionEvent e) 
    {
        try 
        {
            GameData data = GameLoader.load("src/game.json");
            Game game = GameFactory.fromData(data);
            RuleEngine rules = new RuleEngine(data);
            GameController controller = new GameController(game, rules);

            GameWindow gameWin = new GameWindow(controller, data.introText);
            gameWin.setVisible(true);
            this.dispose(); // close launch menu
        } 
        catch (Exception ex) 
        {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to start game.");
        }
    }

    /**
     * Handler for the "LOAD GAME" button.
     * Currently shows a placeholder message indicating that load
     * functionality has not been implemented.
     *
     * @param e the action event triggered by the button
     */
    private void loadGame(ActionEvent e) 
    {
        JOptionPane.showMessageDialog(this, "Load Game not implemented yet.");
    }

    /**
     * Handler for the "SETTINGS" button.
     * Currently shows a placeholder message indicating that settings
     * functionality has not been implemented.
     *
     * @param e the action event triggered by the button
     */
    private void settings(ActionEvent e) 
    {
        JOptionPane.showMessageDialog(this, "Settings not implemented yet.");
    }  
}