/**
 * Represents a non-player character (NPC) in the game world.
 * <p>
 * An {@code NPC} is a {@link GameObject} that can have an associated
 * {@link DialogueTree}, allowing the player to talk to them.
 */
public class NPC extends GameObject 
{
    /**
     * The dialogue tree used when the player talks to this NPC.
     */
    private final DialogueTree dialogue;

    /**
     * Creates a new NPC with the given ID, name, and dialogue tree.
     * <p>
     * The description is initialized as an empty string; any descriptive
     * text is typically provided through dialogue or external data.
     *
     * @param id       unique identifier for this NPC
     * @param name     display name of the NPC
     * @param dialogue the DialogueTree for conversations with this NPC,
     *                 or null if they have no dialogue
     */
    public NPC(String id, String name, DialogueTree dialogue) 
    {
        super(id, name, "", true);
        this.dialogue = dialogue;
    }

    /**
     * Returns the dialogue tree associated with this NPC.
     *
     * @return the DialogueTree, or null if this NPC has no dialogue
     */
    public DialogueTree getDialogue() 
    { 
        return dialogue; 
    }
}