import java.util.ArrayList;
import java.util.List;

/**
 * High-level controller for the game, providing a clean interface
 * between the UI and the core game logic.
 * The GameController validates user input, forwards actions
 * to the Game and RuleEngine, and exposes convenient
 * methods for querying data needed by the UI
 */
public class GameController 
{

    /**
     * The underlying game instance that holds world and player state.
     */
    private final Game game;

    /**
     * Rule engine used to evaluate interactions like using or giving items.
     */
    private final RuleEngine rules;

    /**
     * Creates a new game controller.
     *
     * @param game  the core Game instance to control
     * @param rules the RuleEngine used for applying game rules
     */
    public GameController(Game game, RuleEngine rules) 
    {
        this.game = game;
        this.rules = rules;
    }

    /**
     * Returns the underlying game instance.
     *
     * @return the Game
     */
    public Game getGame() 
    {
        return game;
    }

    /**
     * Attempts to move the player through an exit with the given label.
     * If the label is null or blank, an error message is returned without
     * calling the game.
     *
     * @param exitLabel the label of the exit to take
     * @return the result message from the move action
     */
    public String go(String exitLabel) 
    {
        if (exitLabel == null || exitLabel.isBlank()) 
        {
            return "Select a destination first.";
        }
        return game.move(exitLabel);
    }

    /**
     * Examines an object by name.
     * If the name is null or blank, an error message is returned.
     *
     * @param name the name of the object or NPC to examine
     * @return the result of the examine action
     */
    public String examine(String name) 
    {
        if (name == null || name.isBlank()) 
        {
            return "Select something to examine.";
        }
        return game.examine(name);
    }

    /**
     * Attempts to pick up an item in the current location.
     * If the item name is null or blank, an error message is returned.
     *
     * @param itemName the name of the item to pick up
     * @return the result of the pick-up action
     */
    public String take(String itemName) 
    {
        if (itemName == null || itemName.isBlank()) 
        {
            return "Select an item in the room to pick up.";
        }
        return game.pickUp(itemName);
    }

    /**
     * Drops an item from the player's inventory into the current location.
     * If the item name is null or blank, an error message is returned.
     *
     * @param itemName the name of the item to drop
     * @return the result of the drop action
     */
    public String drop(String itemName) 
    {
        if (itemName == null || itemName.isBlank()) 
        {
            return "Select an item in your inventory to drop.";
        }
        return game.drop(itemName);
    }

    /**
     * Starts a conversation with an NPC in the current location.
     * If the NPC name is null or blank, an error message is returned.
     *
     * @param npcName the name of the NPC to talk to
     * @return the result of the talk action
     */
    public String talk(String npcName) 
    {
        if (npcName == null || npcName.isBlank()) 
        {
            return "Select someone to talk to.";
        }
        return game.talk(npcName);
    }

    /**
     * Uses an item from the player's inventory on a target object or NPC.
     * Validates that both item and target names are provided before
     * delegating to the Game.
     *
     * @param itemName   the name of the item to use
     * @param targetName the name of the target object or NPC
     * @return the result of the use action
     */
    public String use(String itemName, String targetName) 
    {
        if (itemName == null || itemName.isBlank()) 
        {
            return "Select an item to use.";
        }

        if (targetName == null || targetName.isBlank()) 
        {
            return "Select a target for that item.";
        }

        return game.useItemOn(itemName, targetName, rules);
    }

    /**
     * Gives an item from the player's inventory to an NPC.
     * Validates that both item and NPC names are provided before
     * delegating to the Game.
     *
     * @param itemName the name of the item to give
     * @param npcName  the name of the NPC to receive the item
     * @return the result of the give action
     */
    public String give(String itemName, String npcName) 
    {
        if (itemName == null || itemName.isBlank()) 
        {
            return "Select an item to give.";
        }

        if (npcName == null || npcName.isBlank()) 
        {
            return "Select someone to give it to.";
        }
        return game.giveItemTo(itemName, npcName, rules);
    }

    /**
     * Checks whether the game is over.
     *
     * @return true if the game has ended, false otherwise
     */
    public boolean isGameOver() 
    {
        return game.isGameOver();
    }

    /**
     * Returns the type or label of the ending that was reached.
     *
     * @return the ending type, or null if no ending has been reached
     */
    public String getEndingType() 
    {
        return game.getEndingType();
    }

    // --- data for UI lists ---

    /**
     * Returns the name of the player's current location.
     *
     * @return the current location name
     */
    public String getLocationName() 
    {
        return game.getCurrentLocation().getName();
    }

    /**
     * Returns the description of the player's current location.
     *
     * @return the current location description
     */
    public String getLocationDescription() 
    {
        return game.getCurrentLocation().getDescription();
    }

    /**
     * Returns the background image path for the current location.
     *
     * @return the background image path, or {@code null} if none
     */
    public String getBackgroundImagePath() 
    {
        return game.getCurrentLocation().getBackgroundImagePath();
    }

    /**
     * Returns the number of turns taken so far.
     *
     * @return the current turn count
     */
    public int getTurn() 
    {
        return game.getTurnCounter().getTurnsTaken();
    }

    /**
     * Returns the maximum number of turns allowed before the game ends.
     *
     * @return the turn limit
     */
    public int getTurnLimit() 
    {
        return game.getTurnCounter().getTurnLimit();
    }

    /**
     * Returns a list of labels for all exits from the current location.
     * Intended for populating UI controls such as combo boxes or lists.
     *
     * @return a list of exit labels
     */
    public List<String> getExitLabels() 
    {
        List<String> labels = new ArrayList<>();

        for (Exit e : game.getCurrentLocation().getExits()) 
        {
            labels.add(e.getLabel());
        }
        return labels;
    }

    /**
     * Returns the names of all item-type objects in the current location.
     * Non-item objects are filtered out. Intended for room item lists in the UI.
     *
     * @return a list of item names in the current location
     */
    public List<String> getLocationObjectNames()
    {
        List<String> names = new ArrayList<>();

        for (GameObject obj : game.getCurrentLocation().getObjects()) 
        {
            if (obj instanceof Item) 
            {
                names.add(obj.getName());
            }
        }
        return names;
    }

    /**
     * Returns the names of all NPCs in the current location.
     *
     * @return a list of NPC names
     */
    public List<String> getNpcNames() 
    {
        List<String> names = new ArrayList<>();

        for (NPC npc : game.getCurrentLocation().getNpcs()) 
        {
            names.add(npc.getName());
        }
        return names;
    }

    /**
     * Returns the names of all items in the player's inventory.
     *
     * @return a list of inventory item names
     */
    public List<String> getInventoryNames() 
    {
        List<String> names = new ArrayList<>();

        for (Item item : game.getPlayer().getInventory().getItems()) 
        {
            names.add(item.getName());
        }
        return names;
    }

    /**
     * Starts a dialogue with the given NPC and returns the first dialogue node.
     *
     * @param npcName the name of the NPC to start dialogue with
     * @return the starting DialogueNode, or null if the NPC is not found
     */
    public DialogueNode startDialogue(String npcName) 
    {
        NPC npc = game.getCurrentLocation().findNpcByName(npcName);
        if (npc == null) return null;

        return npc.getDialogue().getStartNode();
    }
    
    /**
     * Advances a dialogue with the given NPC, based on the player's choice.
     *
     * @param npcName    the name of the NPC with whom the dialogue is occurring
     * @param current    the current DialogueNode
     * @param choiceIndex the index of the chosen DialogueChoice in the current node's list
     * @return the next DialogueNode in the dialogue, or null if the NPC is not found
     */
    public DialogueNode advanceDialogue(String npcName, DialogueNode current, int choiceIndex) 
    {
        NPC npc = game.getCurrentLocation().findNpcByName(npcName);
        if (npc == null) return null;
    
        DialogueChoice choice = current.getChoices().get(choiceIndex);

        return npc.getDialogue().getNode(choice.getNextNodeId());
    } 
}
