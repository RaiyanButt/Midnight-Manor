/**
 * Data container for a "give item" rule
 * Defines what happens when a specific item is given to a specific NPC,
 * including success/fail text, optional reward, and optional game ending.
 */
public class GiveRuleData 
{
    /**
     * Unique identifier for this give rule.
     */
    public String id;

    /**
     * The ID of the item that must be given.
     */
    public String itemId;

    /**
     * The ID of the NPC who must receive the item.
     */
    public String npcId;

    /**
     * Text shown when the give action succeeds.
     */
    public String successText;

    /**
     * Text shown when the give action fails.
     */
    public String failText;

    /**
     * The ID of an item rewarded to the player on success, or {@code null}
     * if no reward item is given.
     */
    public String rewardItemId;

    /**
     * Indicates whether this rule triggers the end of the game on success.
     */
    public boolean endGame;

    /**
     * The type or label of the ending triggered by this rule, if any.
     */
    public String endingType;
}