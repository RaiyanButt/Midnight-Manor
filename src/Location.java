import java.util.ArrayList;
import java.util.List;

/**
 * Represents a location (room/area) in the game world.
 * A Location has:
 *   An ID, name, description, and background image
 *   Flags for whether it is an ending location and what ending it triggers
 *   Collections of GameObject instances, NPCs, and Exits
 */
public class Location 
{
    /**
     * Unique identifier for this location.
     */
    private final String id;

    /**
     * Display name of the location.
     */
    private final String name;

    /**
     * Description shown when the player enters or inspects the location.
     */
    private final String description;

    /**
     * Path to the background image used when this location is displayed.
     */
    private final String backgroundImagePath;

    /**
     * Indicates whether entering this location triggers an ending.
     */
    private final boolean isEnding;

    /**
     * The type or label of the ending triggered by this location, if any.
     */
    private final String endingType;

    /**
     * Objects present in this location.
     */
    private final List<GameObject> objects = new ArrayList<>();

    /**
     * NPCs currently present in this location.
     */
    private final List<NPC> npcs = new ArrayList<>();

    /**
     * Exits leading from this location to other locations.
     */
    private final List<Exit> exits = new ArrayList<>();

    /**
     * Creates a new location.
     *
     * @param id                  unique identifier for this location
     * @param name                display name of the location
     * @param description         descriptive text for the location
     * @param backgroundImagePath path to the background image for this location
     * @param isEnding            {@code true} if this location triggers an ending
     * @param endingType          type/label of the ending, if {@code isEnding} is true
     */
    public Location(String id,
                    String name,
                    String description,
                    String backgroundImagePath,
                    boolean isEnding,
                    String endingType) 
    {
        this.id = id;
        this.name = name;
        this.description = description;
        this.backgroundImagePath = backgroundImagePath;
        this.isEnding = isEnding;
        this.endingType = endingType;
    }

    /**
     * Returns the unique identifier of this location.
     *
     * @return the location ID
     */
    public String getId() 
    { 
        return id; 
    }

    /**
     * Returns the display name of this location.
     *
     * @return the location name
     */
    public String getName() 
    { 
        return name; 
    }

    /**
     * Returns the description of this location.
     *
     * @return the location description
     */
    public String getDescription() 
    { 
        return description; 
    }

    /**
     * Returns the path to the background image for this location.
     *
     * @return the background image path
     */
    public String getBackgroundImagePath() 
    { 
        return backgroundImagePath; 
    }

    /**
     * Indicates whether this location is an ending location.
     *
     * @return true if entering this location can end the game,
     *         false otherwise
     */
    public boolean isEnding() 
    { 
        return isEnding; 
    }

    /**
     * Returns the type or label of the ending associated with this location.
     *
     * @return the ending type, or null if this is not an ending location
     */
    public String getEndingType() 
    { 
        return endingType; 
    }

    /**
     * Adds an Item to this location as a GameObject.
     *
     * @param item the item to add
     */
    public void addItem(Item item) 
    { 
        objects.add(item); 
    }

    /**
     * Adds a generic GameObject to this location.
     *
     * @param obj the object to add
     */
    public void addObject(GameObject obj) 
    { 
        objects.add(obj); 
    }

    /**
     * Adds an NPC to this location.
     *
     * @param npc the NPC to add
     */
    public void addNpc(NPC npc) 
    { 
        npcs.add(npc); 
    }

    /**
     * Adds an Exit leading out of this location.
     *
     * @param exit the exit to add
     */
    public void addExit(Exit exit) 
    { 
        exits.add(exit); 
    }

    /**
     * Returns a copy of the list of objects currently in this location.
     *
     * @return a list of GameObject instances
     */
    public List<GameObject> getObjects() 
    { 
        return new ArrayList<>(objects); 
    }

    /**
     * Returns a copy of the list of NPCs currently in this location.
     *
     * @return a list of NPC instances
     */
    public List<NPC> getNpcs() 
    { 
        return new ArrayList<>(npcs); 
    }

    /**
     * Returns a copy of the list of exits from this location.
     *
     * @return a list of Exit instances
     */
    public List<Exit> getExits() 
    { 
        return new ArrayList<>(exits); 
    }

    /**
     * Finds an item in this location by its name.
     *
     * @param name the name of the item to find 
     * @return the matching Item, or null if not found
     */
    public Item findItemByName(String name) 
    {
        for (GameObject obj : objects) 
        {
            if (obj instanceof Item && obj.getName().equalsIgnoreCase(name)) 
            {
                return (Item) obj;
            }
        }
        return null;
    }

    /**
     * Removes the given item from this location.
     *
     * @param item the Item to remove
     */
    public void removeItem(Item item) 
    {
        objects.remove(item);
    }

    /**
     * Finds an NPC in this location by name.
     *
     * @param name the name of the NPC to find (case-insensitive)
     * @return the matching NPC, or null if not found
     */
    public NPC findNpcByName(String name) 
    {
        for (NPC npc : npcs) 
        {
            if (npc.getName().equalsIgnoreCase(name)) return npc;
        }
        return null;
    }

    /**
     * Retrieves an exit by its label.
     *
     * @param label the label of the exit (case-insensitive)
     * @return the matching Exit, or null if not found
     */
    public Exit getExitByLabel(String label) 
    {
        for (Exit e : exits) 
        {
            if (e.getLabel().equalsIgnoreCase(label)) return e;
        }
        return null;
    }

    /**
     * Finds an object or NPC in this location by name.
     * This is useful for interactions like "use item on X", where X can
     * be either a GameObject or an NPC.
     *
     * @param name the name of the object or NPC
     * @return the matching GameObject or NPC, or null if none found
     */
    public GameObject findObjectOrNpcByName(String name) 
    {
        for (GameObject obj : objects) 
        {
            if (obj.getName().equalsIgnoreCase(name)) return obj;
        }
        for (NPC npc : npcs) 
        {
            if (npc.getName().equalsIgnoreCase(name)) return npc;
        }
        return null;
    }

    /**
     * Finds an exit that leads to the location with the given ID.
     *
     * @param targetLocationId the ID of the target location
     * @return the Exit leading to that location, or null if none exists
     */
    public Exit getExitTo(String targetLocationId) 
    {
        for (Exit e : exits) 
        {
            Location target = e.getTarget();

            if (target != null && target.getId().equals(targetLocationId)) 
            {
                return e;
            }
        }
        return null;
    }
}