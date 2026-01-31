import java.util.List;

/**
 * Represents an item in the game world.
 * An Item is a GameObject that may be portable and can have
 * a set of string attributes used by game rules (e.g., "sharp", "key", "food").
 */
public class Item extends GameObject 
{
    /**
     * Indicates whether this item can be picked up and carried by the player.
     */
    private final boolean portable;

    /**
     * A list of attribute tags describing this item (e.g., for rule matching).
     */
    private final List<String> attributes;

    /**
     * Creates a new item.
     *
     * @param id          unique identifier for this item
     * @param name        display name of the item
     * @param description text shown when the item is inspected
     * @param portable    {@code true} if the item can be picked up and carried,
     *                    {@code false} otherwise
     * @param attributes  list of attribute tags associated with this item
     */
    public Item(String id,
                String name,
                String description,
                boolean portable,
                List<String> attributes) 
    {
        super(id, name, description, true);
        this.portable = portable;
        this.attributes = attributes;
    }

    /**
     * Indicates whether this item can be carried by the player.
     *
     * @return {@code true} if portable, {@code false} otherwise
     */
    public boolean isPortable() 
    { 
        return portable; 
    }

    /**
     * Returns the list of attribute tags associated with this item.
     *
     * @return a list of attribute strings (may be empty but not {@code null})
     */
    public List<String> getAttributes() 
    { 
        return attributes; 
    }

    /**
     * Performs an interaction between this item and the player.
     * <p>
     * The default implementation does nothing. Item-specific behavior should
     * be implemented by overriding this method if needed.
     *
     * @param player the {@link User} interacting with this item
     */
    @Override
    public void interact(User player) {
    }
}
