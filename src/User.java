/**
 * Represents the player in the game.
 * A User has a display name and an associated Inventory
 * that holds the items they are carrying.
 */
public class User 
{
    /**
     * The player's display name.
     */
    private final String name;

    /**
     * The player's inventory containing their items.
     */
    private final Inventory inventory;

    /**
     * Creates a new user with the given name and inventory.
     *
     * @param name       the display name of the user
     * @param inventory  the Inventory associated with this user
     */
    public User(String name, Inventory inventory) 
    {
        this.name = name;
        this.inventory = inventory;
    }

    /**
     * Returns the user's display name.
     *
     * @return the name of the user
     */
    public String getName() 
    { 
        return name; 
    }

    /**
     * Returns the user's inventory.
     *
     * @return the Inventory for this user
     */
    public Inventory getInventory() 
    { 
        return inventory; 
    }
}