import java.util.List;

/**
 * Data container for defining an item in the game
 * Specifies the item's identity, display properties, whether it is portable,
 * its initial location, and any attribute tags it may have.
 */
public class ItemData 
{
    /**
     * Unique identifier for this item.
     */
    public String id;

    /**
     * Display name of the item.
     */
    public String name;

    /**
     * Description shown when the item is inspected.
     */
    public String description;

    /**
     * Indicates whether the item can be picked up and carried.
     */
    public boolean portable;

    /**
     * The ID of the location where this item initially appears.
     */
    public String initialLocationId;

    /**
     * Attribute tags describing this item
     */
    public List<String> attributes;
}
