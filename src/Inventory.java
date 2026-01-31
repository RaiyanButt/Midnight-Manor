import java.util.ArrayList;
import java.util.List;

/**
 * Represents the player's inventory.
 * Stores a collection of Item objects and provides methods to add,
 * remove, list, and search for items by ID or name.
 */
public class Inventory 
{
    /**
     * Internal list of items currently in the inventory.
     */
    private final List<Item> items = new ArrayList<>();

    /**
     * Adds an item to the inventory if it is not already present.
     *
     * @param item the Item to add
     */
    public void addItem(Item item) 
    {
        if (!items.contains(item)) 
        {
            items.add(item);
        }
    }

    /**
     * Removes an item from the inventory.
     *
     * @param item the Item to remove
     */
    public void removeItem(Item item) 
    {
        items.remove(item);
    }

    /**
     * Returns a copy of the list of items in the inventory.
     * A defensive copy is returned to prevent external modification
     * of the internal list.
     *
     * @return a list of items in the inventory
     */
    public List<Item> getItems() 
    {
        return new ArrayList<>(items);
    }

    /**
     * Finds an item in the inventory by its unique ID.
     *
     * @param id the ID of the item to find
     * @return the matching Item, or null if not found
     */
    public Item findItemById(String id) 
    {
        for (Item i : items) 
        {
            if (i.getId().equals(id)) return i;
        }
        return null;
    }

    /**
     * Finds an item in the inventory by its name, ignoring case.
     *
     * @param name the name of the item to find
     * @return the matching Item, or null if not found
     */
    public Item findItemByName(String name) 
    {
        for (Item i : items) 
        {
            if (i.getName().equalsIgnoreCase(name)) return i;
        }
        return null;
    }
}