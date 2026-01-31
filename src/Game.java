import java.util.Map;

/**
 * Core game controller that manages the world state, player state,
 * and overall game flow for the text adventure.
 * The game keeps track of locations, items, NPCs, the player,
 * turn count, and whether the game has ended. It provides the main
 * actions the player can perform, such as moving, examining, picking
 * up items, talking, and using or giving items.
 */
public class Game 
{
    /**
     * All locations in the game world, keyed by their ID.
     */
    private final Map<String, Location> locations;

    /**
     * All items in the game, keyed by their ID.
     */
    private final Map<String, Item> items;

    /**
     * All NPCs in the game, keyed by their ID.
     */
    private final Map<String, NPC> npcs;

    /**
     * The player character.
     */
    private final User player;

    /**
     * Tracks how many turns have passed and when the game should end.
     */
    private final TurnCounter turnCounter;

    /**
     * The location where the player currently is.
     */
    private Location currentLocation;

    /**
     * Indicates whether the game has ended.
     */
    private boolean gameOver;

    /**
     * A code or label describing which ending was reached.
     */
    private String endingType;

    /**
     * Creates a new game instance with the given world and starting state.
     *
     * @param locations     all locations in the game, keyed by ID
     * @param items         all items in the game, keyed by ID
     * @param npcs          all NPCs in the game, keyed by ID
     * @param player        the player character
     * @param turnCounter   counts turns and can signal time-based game over
     * @param startLocation the location where the player starts
     */
    public Game(Map<String, Location> locations,
                Map<String, Item> items,
                Map<String, NPC> npcs,
                User player,
                TurnCounter turnCounter,
                Location startLocation)             
    {
        this.locations = locations;
        this.items = items;
        this.npcs = npcs;
        this.player = player;
        this.turnCounter = turnCounter;
        this.currentLocation = startLocation;
        this.gameOver = false;
    }

    /**
     * Returns the player's current location.
     *
     * @return the current location
     */
    public Location getCurrentLocation() 
    { 
        return currentLocation; 
    }
    
    /**
     * Returns the player character.
     *
     * @return the User representing the player
     */
    public User getPlayer() 
    { 
        return player; 
    }
    
    /**
     * Returns the turn counter used by this game.
     *
     * @return the Turn Counter
     */
    public TurnCounter getTurnCounter() 
    { 
        return turnCounter; 
    }
    
    /**
     * Checks whether the game has ended.
     *
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() 
    { 
        return gameOver; 
    }
    
    /**
     * Returns the type or label of the ending that was reached.
     *
     * @return the ending type, or null if no ending has been reached
     */
    public String getEndingType() 
    { 
        return endingType; 
    }

    // Helpers for RuleEngine

    /**
     * Retrieves a location by its ID.
     *
     * @param id the ID of the location
     * @return the location with the given ID, or null if not found
     */
    public Location getLocationById(String id) 
    { 
        return locations.get(id); 
    }
    
    /**
     * Retrieves an item by its ID.
     *
     * @param id the ID of the item
     * @return the Item with the given ID, or null if not found
     */
    public Item getItemById(String id) 
    { 
        return items.get(id); 
    }

    // ========= CORE ACTIONS =========

    /**
     * Attempts to move the player through an exit with the given label
     * from the current location.
     * This increments the turn counter and may trigger an ending.
     *
     * @param exitLabel the label of the exit to use
     * @return a description of the move and the new location, optionally
     *         followed by an ending message if the game ends
     */
    public String move(String exitLabel) 
    {
        if (gameOver) return "The game is already over.";

        Exit exit = currentLocation.getExitByLabel(exitLabel);

        if (exit == null) 
        {
            return "You can't go that way.";
        }

        if (exit.isLocked()) 
        {
            return "That way is locked.";
        }

        currentLocation = exit.getTarget();
        turnCounter.increment();

        StringBuilder sb = new StringBuilder();
        sb.append("You move to ").append(currentLocation.getName()).append(".\n");
        sb.append(currentLocation.getDescription());

        String endingMsg = checkEnding();

        if (!endingMsg.isEmpty()) 
        {
            sb.append("\n\n").append(endingMsg);
        }
        return sb.toString();
    }

    /**
     * Examines an object (item or NPC) in the current location
     * or in the player's inventory.
     * This increments the turn counter and may trigger an ending.
     *
     * @param name the name of the object or NPC to examine
     * @return the inspection text, or an error message if not found,
     *         optionally followed by an ending message
     */
    public String examine(String name) 
    {
        if (gameOver) return "The game is already over.";

        GameObject target = null;

        // Check location objects
        Item itemHere = currentLocation.findItemByName(name);

        if (itemHere != null) 
        {
            target = itemHere;
        } 
        else 
        {
            // Check NPCs
            NPC npc = currentLocation.findNpcByName(name);

            if (npc != null) 
            {
                target = npc;
            } 
            else 
            {
                // Check inventory
                Item invItem = player.getInventory().findItemByName(name);
               
                if (invItem != null) 
                {
                    target = invItem;
                }
            }
        }

        if (target == null) 
        {
            return "You don't see that here.";
        }

        turnCounter.increment();
        StringBuilder sb = new StringBuilder(target.inspect());
        String endingMsg = checkEnding();

        if (!endingMsg.isEmpty()) 
        {
            sb.append("\n\n").append(endingMsg);
        }
        return sb.toString();
    }

    /**
     * Attempts to pick up an item from the current location and place it
     * into the player's inventory.
     * This increments the turn counter and may trigger an ending.
     *
     * @param itemName the name of the item to pick up
     * @return a message describing the result of the action,
     *         optionally followed by an ending message
     */
    public String pickUp(String itemName) 
    {
        if (gameOver) return "The game is already over.";

        Item item = currentLocation.findItemByName(itemName);

        if (item == null) 
        {
            return "That isn't here.";
        }

        if (!item.isPortable()) 
        {
            return "You can't pick that up.";
        }

        currentLocation.removeItem(item);
        player.getInventory().addItem(item);

        turnCounter.increment();
        StringBuilder sb = new StringBuilder("You pick up the ").append(item.getName()).append(".");

        String endingMsg = checkEnding();

        if (!endingMsg.isEmpty()) 
        {
            sb.append("\n\n").append(endingMsg);
        }
        return sb.toString();
    }

    /**
     * Drops an item from the player's inventory into the current location.
     * This increments the turn counter and may trigger an ending.
     *
     * @param itemName the name of the item to drop
     * @return a message describing the result of the action,
     *         optionally followed by an ending message
     */
    public String drop(String itemName) 
    {
        if (gameOver) return "The game is already over.";

        Item item = player.getInventory().findItemByName(itemName);

        if (item == null) 
        {
            return "You don't have that.";
        }

        player.getInventory().removeItem(item);
        currentLocation.addItem(item);

        turnCounter.increment();
        StringBuilder sb = new StringBuilder("You drop the ").append(item.getName()).append(".");

        String endingMsg = checkEnding();

        if (!endingMsg.isEmpty()) 
        {
            sb.append("\n\n").append(endingMsg);
        }
        return sb.toString();
    }

    /**
     * Initiates a conversation with an NPC in the current location.
     * This increments the turn counter and may trigger an ending.
     *
     * @param npcName the name of the NPC to talk to
     * @return the initial dialogue text, a message if they have
     *         nothing to say, or an error if they are not present,
     *         optionally followed by an ending message
     */
    public String talk(String npcName) 
    {
        if (gameOver) return "The game is already over.";

        NPC npc = currentLocation.findNpcByName(npcName);

        if (npc == null) 
        {
            return "No one by that name is here.";
        }

        turnCounter.increment();

        if (npc.getDialogue() == null || npc.getDialogue().getStartNode() == null) 
        {
            String msg = npc.getName() + " has nothing to say.";
            String endingMsg = checkEnding();

            if (!endingMsg.isEmpty()) 
            {
                msg += "\n\n" + endingMsg;
            }
            return msg;
        }

        StringBuilder sb = new StringBuilder();
        sb.append(npc.getDialogue().getStartNode().getText());

        String endingMsg = checkEnding();

        if (!endingMsg.isEmpty()) 
        {
            sb.append("\n\n").append(endingMsg);
        }
        return sb.toString();
    }

    /**
     * Uses an item from the player's inventory on a target object or NPC
     * in the current location, applying any relevant rules.
     * This increments the turn counter and may trigger an ending or
     * consume the item.
     *
     * @param itemName   the name of the item in the player's inventory
     * @param targetName the name of the target object or NPC
     * @param rules      the {@link RuleEngine} used to evaluate the action
     * @return the result message from the rule engine, optionally followed
     *         by an ending message
     */
    public String useItemOn(String itemName, String targetName, RuleEngine rules) 
    {
        if (gameOver) return "The game is already over.";

        Item item = player.getInventory().findItemByName(itemName);

        if (item == null) 
        {
            return "You don't have that.";
        }

        GameObject target = currentLocation.findObjectOrNpcByName(targetName);

        if (target == null) 
        {
            return "You can't use that here.";
        }

        RuleResult result = rules.applyUseRule(this, item, target);

        if (result.itemConsumed()) 
        {
            player.getInventory().removeItem(item);
        }

        if (result.endGame()) 
        {
            gameOver = true;
            endingType = result.endingType();
        }

        turnCounter.increment();
        StringBuilder sb = new StringBuilder(result.message());

        String endingMsg = checkEnding();

        if (!endingMsg.isEmpty()) 
        {
            sb.append("\n\n").append(endingMsg);
        }
        return sb.toString();
    }

    /**
     * Gives an item from the player's inventory to an NPC in the current
     * location, applying any relevant rules.
     * This increments the turn counter and may trigger an ending or
     * consume the item.
     *
     * @param itemName the name of the item to give
     * @param npcName  the name of the NPC to receive the item
     * @param rules    the {@link RuleEngine} used to evaluate the action
     * @return the result message from the rule engine, optionally followed
     *         by an ending message
     */
    public String giveItemTo(String itemName, String npcName, RuleEngine rules) 
    {
        if (gameOver) return "The game is already over.";

        Item item = player.getInventory().findItemByName(itemName);

        if (item == null) 
        {
            return "You don't have that.";
        }

        NPC npc = currentLocation.findNpcByName(npcName);

        if (npc == null) 
        {
            return "They aren't here.";
        }

        RuleResult result = rules.applyGiveRule(this, item, npc);

        if (result.itemConsumed()) 
        {
            player.getInventory().removeItem(item);
        }

        if (result.endGame()) 
        {
            gameOver = true;
            endingType = result.endingType();
        }

        turnCounter.increment();
        StringBuilder sb = new StringBuilder(result.message());

        String endingMsg = checkEnding();
        
        if (!endingMsg.isEmpty()) 
        {
            sb.append("\n\n").append(endingMsg);
        }
        return sb.toString();
    }

    /**
     * Checks whether any ending conditions have been met,
     * such as running out of time or entering an ending location.
     * If an ending is triggered, this method updates gameOver
     * and endingType and returns a description of the ending.
     *
     * @return a description of the ending if one occurs, or an empty
     *         string if the game continues
     */
    private String checkEnding() 
    {
        StringBuilder sb = new StringBuilder();

        if (!gameOver && turnCounter.isGameOver()) 
        {
            gameOver = true;
            endingType = "TIMEOUT";
            sb.append("You ran out of time. The mansion consumes you.");
        }

        if (!gameOver && currentLocation.isEnding()) 
        {
            gameOver = true;
            endingType = currentLocation.getEndingType();
            if (sb.length() > 0) sb.append("\n\n");
            sb.append("Ending reached: ").append(endingType).append("\n");
            sb.append(currentLocation.getDescription());
        }

        return sb.toString();
    }
}