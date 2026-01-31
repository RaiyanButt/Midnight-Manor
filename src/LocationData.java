import java.util.List;

/**
 * Data container for defining a location in the game world
 * Specifies the location's identity, description, background image, exits,
 * contained objects and NPCs, and whether it is an ending location.
 */
public class LocationData 
{
    /**
     * Unique identifier for this location.
     */
    public String id;

    /**
     * Display name of the location.
     */
    public String name;

    /**
     * Description shown when the player is in this location.
     */
    public String description;

    /**
     * Path or identifier for the background image associated with this location.
     */
    public String backgroundImage;

    /**
     * Data for all exits leading out of this location.
     */
    public List<ExitData> exits;

    /**
     * IDs of the objects (usually items) present in this location.
     */
    public List<String> objectIds;

    /**
     * IDs of the NPCs present in this location.
     */
    public List<String> npcIds;

    /**
     * Indicates whether this location is an ending location.
     */
    public boolean isEnding;

    /**
     * The type or label of the ending associated with this location, if any.
     */
    public String endingType;
}
