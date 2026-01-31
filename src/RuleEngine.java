import java.util.HashMap;
import java.util.Map;

/**
 * Engine responsible for applying game rules related to using and giving items.
 * The RuleEngine:
 *   Indexes UseRuleData and GiveRuleData from GameData
 *   Looks up rules based on (item, target) or (item, NPC) combinations
 *   Applies effects such as unlocking exits, consuming items, granting rewards,
 *   and triggering endings
 */
public class RuleEngine 
{

    /**
     * Use rules keyed by "itemId->targetId".
     */
    private final Map<String, UseRuleData> useRulesByKey = new HashMap<>();

    /**
     * Give rules keyed by "itemId->npcId".
     */
    private final Map<String, GiveRuleData> giveRulesByKey = new HashMap<>();

    /**
     * Reference to the original GameData from which rules were loaded.
     */
    private final GameData data;

    /**
     * Constructs a RuleEngine and indexes all use and give rules
     * from the provided GameData.
     *
     * @param data the game data containing rule definitions
     */
    public RuleEngine(GameData data) 
    {
        this.data = data;

        if (data.useRules != null) 
        {
            for (UseRuleData r : data.useRules) 
            {
                String key = buildKey(r.itemId, r.targetId);
                useRulesByKey.put(key, r);
            }
        }
        if (data.giveRules != null) 
        {
            for (GiveRuleData r : data.giveRules) 
            {
                String key = buildKey(r.itemId, r.npcId);
                giveRulesByKey.put(key, r);
            }
        }
    }

    /**
     * Builds a composite key from two IDs (e.g., item and target).
     *
     * @param a the first ID (typically an item ID)
     * @param b the second ID (a target object ID or NPC ID)
     * @return a combined key string in the form {@code "a->b"}
     */
    private String buildKey(String a, String b) 
    {
        return a + "->" + b;
    }

    /**
     * Applies a "use item on target" rule, if one exists.
     * Looks up a UseRuleData using the item and target IDs. If found,
     * it may:
     *   Unlock an exit between locations
     *   Consume the item
     *   Trigger an ending
     * Returns a RuleResult describing the outcome.
     *
     * @param game   the current Game instance
     * @param item   the item being used
     * @param target the GameObject the item is used on
     * @return a RuleResult describing what happened
     */
    public RuleResult applyUseRule(Game game, Item item, GameObject target) 
    {
        if (item == null || target == null) 
        {
            return RuleResult.noRule("You can't use that here.");
        }

        String key = buildKey(item.getId(), target.getId());
        UseRuleData rule = useRulesByKey.get(key);

        if (rule == null) 
        {
            return RuleResult.noRule("Nothing happens.");
        }

        // Unlock an exit based on rule configuration
        if (rule.unlockExitFromLocationId != null &&
            rule.unlockExitTargetLocationId != null) 
        {

            Location from = game.getLocationById(rule.unlockExitFromLocationId);

            if (from != null) 
            {
                Exit ex = from.getExitTo(rule.unlockExitTargetLocationId);

                if (ex != null) 
                {
                    ex.unlock();
                }
            }
        }

        return new RuleResult(
                true,
                rule.consumeItem,
                rule.endGame,
                rule.endingType,
                rule.successText != null ? rule.successText : "It seems to work."
        );
    }

    /**
     * Applies a "give item to NPC" rule, if one exists.
     * Looks up a GiveRuleData using the item and NPC IDs. If found,
     * it may:
     *   Give the player a reward item
     *   Consume the given item
     *   Trigger an ending
     * Returns a RuleResult describing the outcome.
     *
     * @param game the current Game instance
     * @param item the item being given
     * @param npc  the NPC receiving the item
     * @return a RuleResult describing what happened
     */
    public RuleResult applyGiveRule(Game game, Item item, NPC npc) 
    {
        if (item == null || npc == null) 
        {
            return RuleResult.noRule("They don't seem interested.");
        }

        String key = buildKey(item.getId(), npc.getId());
        GiveRuleData rule = giveRulesByKey.get(key);

        if (rule == null) 
        {
            return RuleResult.noRule("They don't seem interested.");
        }

        // Optional: grant a reward item
        if (rule.rewardItemId != null) 
        {
            Item reward = game.getItemById(rule.rewardItemId);

            if (reward != null) 
            {
                game.getPlayer().getInventory().addItem(reward);
            }
        }

        return new RuleResult(
                true,
                true, 
                rule.endGame,
                rule.endingType,
                rule.successText != null ? rule.successText : "They accept it."
        );
    }
}
