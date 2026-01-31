/**
 * Represents an exit from one location to another
 * An exit has a label (how it is shown to the player), a target location
 * it leads to, and optional locking behaviour. Some exits may need to be
 * unlocked before the player can use them.
 */
public class Exit 
{
    /**
     * The text label shown for this exit (e.g., "Kitchen", "Bedroom", etc.).
     */
    private final String label;

    /**
     * The location that this exit leads to.
     */
    private final Location target;

    /**
     * Indicates whether this exit requires unlocking before it can be used.
     */
    private final boolean requiresUnlock;

    /**
     * Tracks whether the exit is currently unlocked.
     */
    private boolean unlocked;

    /**
     * Creates a new exit.
     *
     * @param label          the label shown to the player for this exit
     * @param target         the location this exit leads to
     * @param requiresUnlock true if this exit starts locked and must be unlocked,
     *                       false if it is always usable
     */
    public Exit(String label, Location target, boolean requiresUnlock) 
    {
        this.label = label;
        this.target = target;
        this.requiresUnlock = requiresUnlock;
        this.unlocked = !requiresUnlock;
    }

    /**
     * Returns the label of this exit.
     *
     * @return the exit label
     */
    public String getLabel() 
    { 
        return label; 
    }
    
    /**
     * Returns the location that this exit leads to.
     *
     * @return the target location
     */
    public Location getTarget() 
    { 
        return target; 
    }
    
    /**
     * Checks whether this exit is currently locked.
     *
     * @return true if the exit requires unlocking and is not yet unlocked,
     *         false otherwise
     */
    public boolean isLocked() 
    { 
        return requiresUnlock && !unlocked; 
    }

    /**
     * Checks whether this exit is currently unlocked.
     *
     * @return true if the exit can be used, false otherwise
     */
    public boolean isUnlocked() 
    { 
        return !isLocked(); 
    }

    /**
     * Unlocks this exit if it requires unlocking.
     * If the exit does not require unlocking, this method has no effect.
     */
    public void unlock() 
    {
        if (requiresUnlock) 
        {
            unlocked = true;
        }
    }
}