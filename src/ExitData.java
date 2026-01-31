/**
 * Data container for an exit between locations
 * Stores the label shown to the player, the ID of the target location,
 * and whether the exit must be unlocked before it can be used.
 */
public class ExitData 
{
    /**
     * The text label shown for this exit.
     */
    public String label;

    /**
     * The identifier of the location this exit leads to.
     */
    public String targetLocationId;

    /**
     * Indicates whether this exit requires unlocking.
     */
    public boolean requiresUnlock;
}