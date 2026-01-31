import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.util.List;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/**
 * Main game window for the Midnight Manor game.
 * This class is responsible for:
 *   Displaying the current scene, location, turn count, and narrator text
 *   Rendering the player's inventory and available actions
 *   Forwarding user actions to the GameController
 *   Handling dialogue, item interactions, and movement via dialogs
 *   Playing background music through MusicPlayer
 */
public class GameWindow extends JFrame 
{

    /**
     * Controller used to interact with the underlying Game logic.
     */
    private final GameController controller;

    /**
     * Label showing the current turn number.
     */
    private JLabel lblTurn;

    /**
     * Label showing the current location name.
     */
    private JLabel lblLocation;

    /**
     * Text area for narrator messages and feedback to the player.
     */
    private JTextArea txtNarrator;

    /**
     * Panel displaying the player's inventory items.
     */
    private JPanel inventoryPanel;

    /**
     * Panel that renders the scene background image.
     */
    private ScenePanel scenePanel;

    /**
     * Background music player for the game.
     */
    private MusicPlayer musicPlayer;

    /**
     * Last narrator message shown to the player.
     */
    private String lastMsg;

    /**
     * Constructs a new game window and initializes the UI.
     *
     * @param controller the GameController used to drive game actions
     * @param introText  the initial text shown by the narrator when the game starts
     */
    public GameWindow(GameController controller, String introText) 
    {
        this.controller = controller;
        this.lastMsg = introText; 
        musicPlayer = new MusicPlayer("/audio/main_theme.wav");
        musicPlayer.playLoop();
        initUI();
        refreshUI();
    }

    /**
     * Initializes and lays out all UI components in the window.
     * Sets up the top bar, scene panel, narrator bar, action buttons, and
     * inventory bar.
     */
    private void initUI() 
    {
        setTitle("Midnight Manor");
        setSize(1152, 768);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Root container uses BorderLayout
        JPanel root = new JPanel(new BorderLayout());
        setContentPane(root);

        // ---------------- TOP BAR ----------------
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.BLACK);
        topBar.setBorder(new EmptyBorder(5, 10, 5, 10));

        // left side: location + turn
        JPanel leftPanel = new JPanel();
        leftPanel.setOpaque(false); // keep black background from parent
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.X_AXIS));

        lblLocation = new JLabel("Foyer");
        lblLocation.setForeground(Color.WHITE);
        lblLocation.setFont(new Font("Monospaced", Font.BOLD, 16));

        lblTurn = new JLabel("Turn: 0");
        lblTurn.setForeground(Color.WHITE);
        lblTurn.setFont(new Font("Monospaced", Font.BOLD, 16));

        leftPanel.add(lblLocation);
        leftPanel.add(Box.createHorizontalStrut(20)); // spacing
        leftPanel.add(lblTurn);

        JLabel menuIcon = new JLabel("≡");
        menuIcon.setForeground(Color.WHITE);
        menuIcon.setFont(new Font("SansSerif", Font.BOLD, 20));
        menuIcon.setHorizontalAlignment(SwingConstants.RIGHT);

        topBar.add(leftPanel, BorderLayout.WEST);
        topBar.add(menuIcon, BorderLayout.EAST);

        root.add(topBar, BorderLayout.NORTH);

        
        // ---------------- CENTER SCENE ----------------
        scenePanel = new ScenePanel();
        scenePanel.setPreferredSize(new Dimension(1152, 500));
        root.add(scenePanel, BorderLayout.CENTER);

        // ---------------- LOWER PANEL STACK ----------------
        // A vertical layout for narrator + actions + inventory
        JPanel bottomStack = new JPanel();
        bottomStack.setLayout(new BoxLayout(bottomStack, BoxLayout.Y_AXIS));
        root.add(bottomStack, BorderLayout.SOUTH);

        // Narrator bar
        txtNarrator = new JTextArea(2, 20);
        txtNarrator.setEditable(false);
        txtNarrator.setLineWrap(true);
        txtNarrator.setWrapStyleWord(true);
        txtNarrator.setBackground(new Color(20, 20, 20));
        txtNarrator.setForeground(Color.WHITE);
        txtNarrator.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtNarrator.setBorder(new EmptyBorder(8, 8, 8, 8));

        bottomStack.add(txtNarrator);

        // ---------------- ACTION BUTTON GRID ----------------
        JPanel actions = new JPanel(new GridLayout(2, 3, 4, 4));
        actions.setBorder(new EmptyBorder(6, 6, 6, 6));

        addAction(actions, "PICK UP", this::onPickUp);
        addAction(actions, "DROP", this::onDrop);
        addAction(actions, "EXAMINE", this::onExamine);
        addAction(actions, "USE", this::onUse);
        addAction(actions, "GO", this::onGo);
        addAction(actions, "TALK", this::onTalk);
        addAction(actions, "GIVE", this::onGive);
        addAction(actions, "QUIT", this::onQuit);

        bottomStack.add(actions);

        // ---------------- INVENTORY BAR ----------------
        inventoryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inventoryPanel.setBackground(Color.BLACK);
        inventoryPanel.setBorder(new EmptyBorder(5, 10, 5, 10));

        bottomStack.add(inventoryPanel);
    }

    /**
     * Helper for creating a button with the given text and action handler
     * and adding it to the supplied panel.
     *
     * @param panel   the parent panel to add the button to
     * @param text    the text of the button
     * @param handler a consumer that handles the {@link ActionEvent}
     */
    private void addAction(JPanel panel, String text, java.util.function.Consumer<ActionEvent> handler) 
    {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Monospaced", Font.BOLD, 14));
        btn.addActionListener(e -> handler.accept(e));
        panel.add(btn);
    }

    /**
     * Updates all UI elements based on the current game state.
     * Refreshes location name, turn count, narrator text, scene background,
     * and inventory display.
     */
    private void refreshUI() 
    {
        lblTurn.setText("Turn: " + controller.getTurn());
        lblLocation.setText(controller.getLocationName());

        txtNarrator.setText("Narrator: " + lastMsg);

        scenePanel.setBackgroundImage(controller.getBackgroundImagePath());

        inventoryPanel.removeAll();

        for (String itemName : controller.getInventoryNames()) 
        {
            JLabel lbl = new JLabel(itemName);
            lbl.setForeground(Color.WHITE);
            lbl.setFont(new Font("Monospaced", Font.PLAIN, 14));
            inventoryPanel.add(lbl);
        }

        revalidate();
        repaint();
    }

    /**
     * Updates the last narrator message, refreshes the UI, and shows a
     * game over dialog if the game has ended.
     *
     * @param msg the new narrator message to display
     */
    private void updateAndShow(String msg) 
    {
        lastMsg = msg;
        refreshUI();

        if (controller.isGameOver()) 
        {
            JOptionPane.showMessageDialog(this,
                    "Ending: " + controller.getEndingType(),
                    "Game Over",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // -------- ACTION HANDLERS --------

    /**
     * Handles the "PICK UP" action.
     * Prompts the player to choose an item in the room to pick up, if any.
     *
     * @param e the action event
     */
    private void onPickUp(ActionEvent e) 
    {
        var objectsHere = controller.getLocationObjectNames();

        if (objectsHere == null || objectsHere.isEmpty()) 
        {
            updateAndShow("There is nothing here to pick up.");
            return;
        }
    
        String toPick = chooseFromList("Pick Up", "What do you want to pick up?", objectsHere);
        if (toPick == null) return; // cancelled
    
        updateAndShow(controller.take(toPick));
    }
    
    /**
     * Handles the "DROP" action.
     * Prompts the player to choose an item from their inventory to drop.
     *
     * @param e the action event
     */
    private void onDrop(ActionEvent e) 
    {
        var inv = controller.getInventoryNames();

        if (inv == null || inv.isEmpty()) 
        {
            updateAndShow("You are not carrying anything to drop.");
            return;
        }
    
        String toDrop = chooseFromList("Drop", "What do you want to drop?", inv);
        if (toDrop == null) return;
    
        updateAndShow(controller.drop(toDrop));
    }
    
    /**
     * Handles the "EXAMINE" action.
     * Lets the player choose an object or inventory item to examine.
     *
     * @param e the action event
     */
    private void onExamine(ActionEvent e) 
    {
        java.util.List<String> options = new java.util.ArrayList<>();
        options.addAll(controller.getLocationObjectNames());
        options.addAll(controller.getInventoryNames());
    
        if (options.isEmpty()) 
        {
            updateAndShow("There is nothing to examine.");
            return;
        }
    
        String target = chooseFromList("Examine", "What do you want to examine?", options);
        if (target == null) return;
    
        updateAndShow(controller.examine(target));
    }
    
    /**
     * Handles the "USE" action.
     * Lets the player pick an item from their inventory and a target object
     * in the current location to use it on.
     *
     * @param e the action event
     */
    private void onUse(ActionEvent e) 
    {
        var inv = controller.getInventoryNames();

        if (inv == null || inv.isEmpty()) 
        {
            updateAndShow("You have no items to use.");
            return;
        }
    
        String item = chooseFromList("Use", "Which item do you want to use?", inv);
        if (item == null) return;
    
        var targets = controller.getLocationObjectNames();

        if (targets == null || targets.isEmpty()) 
        {
            updateAndShow("There is nothing here to use that on.");
            return;
        }
    
        String target = chooseFromList("Use", "Use " + item + " on what?", targets);
        if (target == null) return;
    
        updateAndShow(controller.use(item, target));
    }
    
    /**
     * Handles the "GO" action.
     * Presents the available exits from the current location and moves
     * the player through the chosen exit.
     *
     * @param e the action event
     */
    private void onGo(ActionEvent e) 
    {
        java.util.List<String> exits = controller.getExitLabels();
    
        if (exits == null || exits.isEmpty()) 
        {
            updateAndShow("You can't go anywhere from here.");
            return;
        }
    
        String choice = (String) JOptionPane.showInputDialog(
                this,
                "Choose a direction:",
                "Go",
                JOptionPane.PLAIN_MESSAGE,
                null,
                exits.toArray(),
                exits.get(0)
        );
    
        if (choice == null) 
        {
            return;
        }
    
        updateAndShow(controller.go(choice));
    }
    
    /**
     * Handles the "TALK" action.
     * Lets the player choose an NPC to talk to and runs a dialogue loop
     * using DialogueNode and DialogueChoice dialogs.
     *
     * @param e the action event
     */
    private void onTalk(ActionEvent e) 
    {
        var npcNames = controller.getNpcNames();

        if (npcNames == null || npcNames.isEmpty()) 
        {
            updateAndShow("There is no one here to talk to.");
            return;
        }
    
        // choose NPC
        String npcName = chooseFromList("Talk", "Who do you want to talk to?", npcNames);
        if (npcName == null) return;
    
        // load start node
        DialogueNode node = controller.startDialogue(npcName);
        if (node == null) 
        {
            updateAndShow("There is no response.");
            return;
        }
    
        // dialogue loop
        while (node != null) 
        {
    
            JOptionPane.showMessageDialog(
                    this,
                    node.getText(),
                    npcName,
                    JOptionPane.PLAIN_MESSAGE
            );
    
            if (node.isEndNode() || !node.hasChoices()) 
            {
                updateAndShow(npcName + " has nothing more to say.");
                return;
            }
    
            // build choices
            List<DialogueChoice> choices = node.getChoices();
            String[] choiceTexts = new String[choices.size()];

            for (int i = 0; i < choices.size(); i++) 
            {
                choiceTexts[i] = choices.get(i).getText();
            }
    
            // display choices
            String chosen = (String) JOptionPane.showInputDialog(
                    this,
                    "Choose a response:",
                    npcName,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    choiceTexts,
                    choiceTexts[0]
            );
    
            if (chosen == null) 
            {
                updateAndShow("You stop talking.");
                return;
            }
    
            // find index of chosen choice
            int index = java.util.Arrays.asList(choiceTexts).indexOf(chosen);
    
            // advance dialogue
            node = controller.advanceDialogue(npcName, node, index);
        }
    }
    
    /**
     * Handles the "GIVE" action.
     * Lets the player choose an inventory item and an NPC to give it to.
     *
     * @param e the action event
     */
    private void onGive(ActionEvent e) 
    {
        var inv = controller.getInventoryNames();

        if (inv == null || inv.isEmpty()) 
        {
            updateAndShow("You have nothing to give.");
            return;
        }
    
        var npcs = controller.getNpcNames();

        if (npcs == null || npcs.isEmpty()) 
        {
            updateAndShow("There is no one here to give items to.");
            return;
        }
    
        String item = chooseFromList("Give", "Which item do you want to give?", inv);
        if (item == null) return;
    
        String npc = chooseFromList("Give", "Give " + item + " to whom?", npcs);
        if (npc == null) return;
    
        updateAndShow(controller.give(item, npc));
    }
    
    /**
     * Handles the "QUIT" action.
     * Shows a confirmation dialog, and exits the application if confirmed.
     *
     * @param e the action event
     */
    private void onQuit(ActionEvent e) 
    {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to quit?",
                "Quit Game",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
    
        if (choice == JOptionPane.YES_OPTION) 
        {
            dispose();
            System.exit(0);
        }
    }
    
    /**
     * Presents a simple chooser dialog with the given title and prompt,
     * using the provided string options.
     *
     * @param title   the title of the dialog
     * @param prompt  the message shown to the user
     * @param options the list of options to choose from
     * @return the chosen option as a string, or {@code null} if cancelled
     */
    private String chooseFromList(String title, String prompt, java.util.List<String> options) 
    {
        if (options == null || options.isEmpty()) 
        {
            return null;
        }
    
        Object choice = JOptionPane.showInputDialog(
                this,
                prompt,
                title,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options.toArray(),
                options.get(0)
        );
    
        return (choice == null) ? null : choice.toString();
    }

    // ---------- ScenePanel ----------

    /**
     * Panel responsible for rendering the current scene's background image.
     * The image is scaled to fit the panel's size whenever it is painted.
     */
    static class ScenePanel extends JPanel 
    {
        /**
         * The background image for the current scene, or {@code null} if none.
         */
        private BufferedImage bg;

        /**
         * Loads and sets the background image from the given file path.
         * If the image cannot be loaded, the background image is cleared
         * and a message is printed to standard output.
         *
         * @param path the file system path of the image to load
         */
        public void setBackgroundImage(String path) 
        {
            try 
            {
                bg = ImageIO.read(new File(path));
            } 
            catch (Exception e) 
            {
                System.out.println("Image not found: " + path);
                bg = null;
            }
            repaint();
        }

        /**
         * Paints the background image scaled to fill the panel, if one is set.
         *
         * @param g the {@link Graphics} context to use for painting
         */
        @Override
        protected void paintComponent(Graphics g) 
        {
            super.paintComponent(g);

            if (bg != null) 
            {
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), null);
            }
        }
    }
}