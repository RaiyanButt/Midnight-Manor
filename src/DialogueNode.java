import java.util.ArrayList;
import java.util.List;

/**
 * Represents a node in a dialogue tree.
 * Each node has an ID, some dialogue text, a list of choices that
 * can be taken from this node, and a flag indicating whether it is
 * an end node (no further dialogue).
 */
public class DialogueNode 
{
    /**
     * Unique identifier for this dialogue node.
     */
    private final String id;

    /**
     * The dialogue text displayed when this node is reached.
     */
    private final String text;

    /**
     * The list of choices available from this node.
     */
    private final List<DialogueChoice> choices;

    /**
     * Indicates whether this node is a terminal node in the dialogue.
     */
    private final boolean endNode;

    /**
     * Creates a new dialogue node.
     *
     * @param id       the unique identifier for this node
     * @param text     the dialogue text to display
     * @param choices  the list of choices from this node;
     * @param endNode  true if this node is an end node,
     *                 false otherwise.
     */
    public DialogueNode(String id, String text, List<DialogueChoice> choices, boolean endNode) 
    {
        this.id = id;
        this.text = text;
        this.choices = choices != null ? choices : new ArrayList<>();
        this.endNode = endNode;
    }

    /**
     * Returns the unique identifier of this dialogue node.
     *
     * @return the node ID
     */
    public String getId() 
    { 
        return id;     
    }

    /**
     * Returns the dialogue text for this node.
     *
     * @return the dialogue text
     */
    public String getText() 
    { 
        return text; 
    }

    /**
     * Returns a copy of the list of choices available from this node.
     *
     * @return a list of dialogue choices
     */
    public List<DialogueChoice> getChoices() 
    { 
        return new ArrayList<>(choices); 
    }
    
    /**
     * Indicates whether this node is a terminal node in the dialogue.
     *
     * @return true if this is an end node, false otherwise
     */
    public boolean isEndNode() 
    { 
        return endNode; 
    }
    
    /**
     * Checks whether this node has any available choices.
     *
     * @return true if there is at least one choice,
     *         false otherwise
     */
    public boolean hasChoices() 
    {
        return choices != null && !choices.isEmpty();
    }
}