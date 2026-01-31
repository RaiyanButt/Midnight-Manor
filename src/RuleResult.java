/**
 * Represents the outcome of applying a game rule, such as using or giving an item.
 * A RuleResult indicates whether the rule succeeded, whether the item
 * was consumed, whether the game should end, what ending (if any) was triggered,
 * and a message describing the result.
 */
public class RuleResult 
{
    /**
     * Indicates whether the rule was successfully applied.
     */
    private final boolean success;

    /**
     * Indicates whether the item involved in the rule was consumed.
     */
    private final boolean itemConsumed;

    /**
     * Indicates whether this rule triggers the end of the game.
     */
    private final boolean endGame;

    /**
     * Type or label of the ending triggered by this rule, or null
     * if no specific ending type is associated.
     */
    private final String endingType; // may be null

    /**
     * Message describing the outcome of the rule
     */
    private final String message;

    /**
     * Creates a new RuleResult.
     *
     * @param success      true if the rule succeeded; false otherwise
     * @param itemConsumed true if the item was consumed by this rule
     * @param endGame      true if this rule causes the game to end
     * @param endingType   the ending type label, or null if not applicable
     * @param message      descriptive message about the result
     */
    public RuleResult(boolean success,
                      boolean itemConsumed,
                      boolean endGame,
                      String endingType,
                      String message) 
    {
        this.success = success;
        this.itemConsumed = itemConsumed;
        this.endGame = endGame;
        this.endingType = endingType;
        this.message = message;
    }

    /**
     * Indicates whether the rule was successfully applied.
     *
     * @return true if the rule was successful, false otherwise
     */
    public boolean isSuccess() 
    { 
        return success; 
    }

    /**
     * Indicates whether the item involved in the rule was consumed.
     *
     * @return true if the item was consumed, false otherwise
     */
    public boolean itemConsumed() 
    { 
        return itemConsumed; 
    }

    /**
     * Indicates whether this rule triggers the end of the game.
     *
     * @return true if the game should end, false otherwise
     */
    public boolean endGame() 
    { 
        return endGame; 
    }

    /**
     * Returns the type or label of the ending triggered by this rule.
     *
     * @return the ending type, or null if no specific ending is set
     */
    public String endingType() 
    { 
        return endingType; 
    }

    /**
     * Returns the message describing the outcome of the rule.
     *
     * @return the result message
     */
    public String message() 
    { 
        return message; 
    }

    /**
     * Creates a RuleResult representing the absence of a matching rule.
     * This is typically used when no special behavior is defined for an action.
     *
     * @param message feedback message to show
     * @return a RuleResult indicating that no rule was applied
     */
    public static RuleResult noRule(String message) 
    {
        return new RuleResult(false, false, false, null, message);
    }
}