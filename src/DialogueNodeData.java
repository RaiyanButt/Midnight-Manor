import java.util.List;

/**
 * Data container for a dialogue node
 * Contains the node's identifier, dialogue text, the raw choice data
 * leading out of this node, and a flag indicating if it is an end node.
 */
public class DialogueNodeData 
{
    /**
     * Unique identifier for this dialogue node.
     */
    public String id;

    /**
     * The dialogue text displayed when this node is reached.
     */
    public String text;

    /**
     * The list of dialogue choices available from this node.
     */
    public List<DialogueChoiceData> choices;

    /**
     * Indicates whether this node is a terminal node in the dialogue.
     */
    public boolean endNode;
}