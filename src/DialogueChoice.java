/**
 * Represents a single dialogue option that a player can choose.
 * Each choice has the text shown to the player and an ID pointing
 * to the next dialogue node.
 */
public class DialogueChoice 
{
    /**
     * The text displayed to the player for this choice.
     */
    private final String text;

    /**
     * The identifier of the next dialogue node that this choice leads to.
     */
    private final String nextNodeId;

    /**
     * Creates a new dialogue choice.
     *
     * @param text       the text to display for this choice
     * @param nextNodeId the ID of the next dialogue node to go to
     */
    public DialogueChoice(String text, String nextNodeId) 
    {
        this.text = text;
        this.nextNodeId = nextNodeId;
    }

    /**
     * Returns the text shown to the player for this choice.
     *
     * @return the choice text
     */
    public String getText() 
    { 
        return text; 
    }
    
    /**
     * Returns the identifier of the next dialogue node.
     *
     * @return the ID of the next dialogue node
     */
    public String getNextNodeId() 
    { 
        return nextNodeId; 
    }
}