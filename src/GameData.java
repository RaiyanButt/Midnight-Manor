import java.util.List;

/**
 * Data container for the overall game configuration
 * Holds data about the game as well as world data such as locations, items, NPCs, dialogue trees, and rules.
 */
public class GameData 
{
    /**
     * The title of the game.
     */
    public String title;

    /**
     * Introductory text shown to the player at the start of the game.
     */
    public String introText;

    /**
     * The ID of the location where the player starts.
     */
    public String startLocationId;

    /**
     * Maximum number of turns the player is allowed before the game ends.
     */
    public int turnLimit;

    /**
     * All locations in the game world.
     */
    public List<LocationData> locations;

    /**
     * All items that can exist in the game.
     */
    public List<ItemData> items;

    /**
     * All NPCs that appear in the game.
     */
    public List<NpcData> npcs;

    /**
     * All dialogue trees used by NPCs or other game elements.
     */
    public List<DialogueTreeData> dialogueTrees;

    /**
     * Rule definitions for using items on objects or NPCs.
     */
    public List<UseRuleData> useRules;

    /**
     * Rule definitions for giving items to NPCs.
     */
    public List<GiveRuleData> giveRules;
}
