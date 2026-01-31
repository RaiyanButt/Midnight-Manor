/**
 * Data container for a "use item on target" rule
 * Defines what happens when a specific item is used on a specific target,
 * including descriptive text, success/fail messages, optional exit unlocks,
 * item consumption, and optional game endings.
 */
public class UseRuleData 
{
    /**
     * Unique identifier for this use rule.
     */
    public String id;

    /**
     * The ID of the item that must be used.
     */
    public String itemId;

    /**
     * The ID of the target GameObject this item is used on.
     */
    public String targetId;

    /**
     * Optional description of the rule, useful for documentation or debugging.
     */
    public String description;

    /**
     * Text shown when the use action succeeds.
     */
    public String successText;

    /**
     * Text shown when the use action fails.
     */
    public String failText;

    /**
     * The ID of the location from which an exit should be unlocked, if applicable.
     */
    public String unlockExitFromLocationId;

    /**
     * The ID of the target location that the unlocked exit should lead to, if applicable.
     */
    public String unlockExitTargetLocationId;

    /**
     * Indicates whether the item should be consumed after a successful use.
     */
    public boolean consumeItem;

    /**
     * Indicates whether this rule triggers the end of the game on success.
     */
    public boolean endGame;

    /**
     * The type or label of the ending triggered by this rule, if any.
     */
    public String endingType;
}