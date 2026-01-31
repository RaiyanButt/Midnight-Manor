/**
 * Base class for all interactive objects in the game world.
 * A GameObject has an ID, name, description, and a flag indicating
 * whether it can be interacted with.
 */
public abstract class GameObject 
{
    /**
     * Unique identifier for this game object.
     */
    protected final String id;

    /**
     * Display name of this object.
     */
    protected String name;

    /**
     * Text description shown when the object is inspected.
     */
    protected String description;

    /**
     * Indicates whether the player can interact with this object.
     */
    protected boolean interactable;

    /**
     * Constructs a new game object.
     *
     * @param id           unique identifier for this object
     * @param name         display name of the object
     * @param description  description shown when inspecting the object
     * @param interactable true if the object can be interacted with,
     *                     false otherwise
     */
    public GameObject(String id, String name, String description, boolean interactable) 
    {
        this.id = id;
        this.name = name;
        this.description = description;
        this.interactable = interactable;
    }

    /**
     * Returns a description of this object, typically shown when the
     * player examines or inspects it.
     *
     * @return the object's description
     */
    public String inspect() 
    { 
        return description; 
    }

    /**
     * Indicates whether this object can be interacted with.
     *
     * @return true if the object is interactable, false otherwise
     */
    public boolean isInteractable() 
    {
        return interactable; 
    }

    /**
     * Performs an interaction between this object and the player.
     * The default implementation does nothing. Subclasses should override
     * this method to implement specific interaction behavior.
     *
     * @param player the User interacting with this object
     */
    public void interact(User player) 
    {
        // default: do nothing
    }

    /**
     * Returns the unique identifier of this object.
     *
     * @return the object ID
     */
    public String getId() 
    { 
        return id; 
    }

    /**
     * Returns the display name of this object.
     *
     * @return the object name
     */
    public String getName() 
    { 
        return name; 
    }

    /**
     * Returns the description of this object.
     *
     * @return the object description
     */
    public String getDescription() 
    { 
        return description; 
    }
}
