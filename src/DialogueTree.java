import java.util.*;

/**
 * Represents an entire dialogue tree composed of interconnected dialogue nodes.
 * Holds a collection of nodes, each identified by an ID and a reference to the starting node of the dialogue.
 */
public class DialogueTree 
{
    /**
     * Map of node IDs to their corresponding {@link DialogueNode} instances.
     */
    private final Map<String, DialogueNode> nodes;

    /**
     * The starting node of this dialogue tree.
     */
    private final DialogueNode startNode;

    /**
     * Creates a new dialogue tree.
     *
     * @param nodes     a map of node IDs to dialogue nodes
     * @param startNode the starting node of the dialogue tree
     */
    public DialogueTree(Map<String, DialogueNode> nodes, DialogueNode startNode) 
    {
        this.nodes = nodes;
        this.startNode = startNode;
    }

    /**
     * Returns the starting node of this dialogue tree.
     *
     * @return the start {@link DialogueNode}
     */
    public DialogueNode getStartNode() 
    { 
        return startNode; 
    }
    
    /**
     * Retrieves a dialogue node by its identifier.
     *
     * @param id the ID of the node to retrieve
     * @return the {@link DialogueNode} with the given ID,
     *         or {@code null} if no such node exists
     */
    public DialogueNode getNode(String id) 
    { 
        return nodes.get(id); 
    }

    /**
     * Creats DialogueTree instance from the given data object.
     * Converts raw DialogueTreeData, DialogueNodeData, and DialogueChoiceData objects
     * into fully constructed DialogueTree, DialogueNode and DialogueChoice objects.
     *
     * @param data the source data for constructing the dialogue tree
     * @return a new {@code DialogueTree} based on the provided data
     */
    public static DialogueTree fromData(DialogueTreeData data) 
    {
        Map<String, DialogueNode> nodeMap = new HashMap<>();

        if (data.nodes != null) 
        {
            for (DialogueNodeData nd : data.nodes) 
            {
                List<DialogueChoice> choices = new ArrayList<>();

                if (nd.choices != null) 
                {
                    for (DialogueChoiceData cd : nd.choices) 
                    {
                        choices.add(new DialogueChoice(cd.text, cd.nextNodeId));
                    }
                }

                DialogueNode node = new DialogueNode(nd.id, nd.text, choices, nd.endNode);
                nodeMap.put(nd.id, node);
            }
        }
        DialogueNode start = nodeMap.get(data.startNodeId);
        return new DialogueTree(nodeMap, start);
    }
}
