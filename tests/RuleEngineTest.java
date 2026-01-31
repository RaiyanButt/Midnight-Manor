import java.util.ArrayList;
import java.util.List;

/**
 * Verifies that both applyUseRule and applyGiveRule methods in RuleEngine function as expected.
 */

public class RuleEngineTest {

    @SimpleTest
    public void applyUseRuleUnlocksExitAndConsumesItem() {
        Location workshop = TestObjects.location("workshop", "Workshop");
        Location attic = TestObjects.location("attic", "Attic");
        Exit hatch = new Exit("Climb", attic, true);
        workshop.addExit(hatch);

        Item gear = TestObjects.portableItem("gear", "Gear");
        Item doll = TestObjects.staticItem("doll", "Doll");

        TestGameBuilder builder = new TestGameBuilder()
                .setStart(workshop)
                .addLocation(attic)
                .addItem(gear)
                .addItem(doll);
        Game game = builder.build();
        game.getPlayer().getInventory().addItem(gear);

        UseRuleData rule = new UseRuleData();
        rule.id = "useGear";
        rule.itemId = "gear";
        rule.targetId = "doll";
        rule.unlockExitFromLocationId = "workshop";
        rule.unlockExitTargetLocationId = "attic";
        rule.consumeItem = true;
        rule.successText = "Doll repaired";

        GameData data = new GameData();
        data.useRules = java.util.Arrays.asList(rule);
        data.giveRules = new ArrayList<>();

        RuleEngine engine = new RuleEngine(data);

        RuleResult result = engine.applyUseRule(game, gear, doll);

        Assertions.assertTrue(result.isSuccess(), "Use rule should succeed.");
        Assertions.assertTrue(result.itemConsumed(), "Rule should mark item consumed.");
        Assertions.assertTrue(hatch.isUnlocked(), "Exit should be unlocked.");
    }

    @SimpleTest
    public void applyGiveRuleRewardsPlayer() {
        Location attic = TestObjects.location("attic", "Attic");
        TestGameBuilder builder = new TestGameBuilder().setStart(attic);

        Item fish = TestObjects.portableItem("fish", "Fish");
        Item masterKey = TestObjects.portableItem("masterKey", "Master Key");
        builder.addItem(fish).addItem(masterKey);

        NPC cat = new NPC("cat", "Cat", TestObjects.simpleDialogue("cat1", "Meow"));
        builder.addNpc(cat);

        Game game = builder.build();
        game.getPlayer().getInventory().addItem(fish);

        GiveRuleData rule = new GiveRuleData();
        rule.id = "giveFish";
        rule.itemId = "fish";
        rule.npcId = "cat";
        rule.rewardItemId = "masterKey";
        rule.successText = "The cat purrs.";

        GameData data = new GameData();
        data.giveRules = java.util.Arrays.asList(rule);
        data.useRules = new ArrayList<>();

        RuleEngine engine = new RuleEngine(data);

        RuleResult result = engine.applyGiveRule(game, fish, cat);

        Assertions.assertTrue(result.isSuccess(), "Give rule should succeed.");
        Assertions.assertNotNull(game.getPlayer().getInventory().findItemById("masterKey"),
                "Reward item should be added to inventory.");
    }
}
