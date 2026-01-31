/**
 * Data container for a dialogue choice.
 * Holds the raw text of the choice and the ID of the next
 * dialogue node that this choice leads to.
 */
public class DialogueChoiceData 
{
    /**
     * The text displayed to the player for this dialogue choice.
     */
    public String text;

    /**
     * The identifier of the next dialogue node that this choice leads to.
     */
    public String nextNodeId;
}