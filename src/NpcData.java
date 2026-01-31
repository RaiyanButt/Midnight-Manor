/**
 * Data container for defining a non-player character (NPC) in the game
 * Specifies the NPC's identity, display name, the location where they appear,
 * and the dialogue tree they use.
 */
public class NpcData 
{
    /**
     * Unique identifier for this NPC.
     */
    public String id;

    /**
     * Display name of the NPC.
     */
    public String name;

    /**
     * The ID of the location where this NPC is initially placed.
     */
    public String locationId;

    /**
     * The ID of the DialogueTreeData used for this NPC's dialogue.
     */
    public String dialogueTreeId;
}
