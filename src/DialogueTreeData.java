import java.util.List;

/**
 * Data container for an entire dialogue tree
 * Contains a tree identifier, the ID of the starting node, and
 * the list of all node data objects in the tree.
 */
public class DialogueTreeData 
{
    /**
     * Unique identifier for this dialogue tree.
     */
    public String id;

    /**
     * The ID of the node where the dialogue begins.
     */
    public String startNodeId;

    /**
     * The list of node data objects that make up this dialogue tree.
     */
    public List<DialogueNodeData> nodes;
}
