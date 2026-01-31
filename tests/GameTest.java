public class GameTest {

    /**
     * Tests the core gameplay actions: moving between locations, picking up items,
     * using items on objects, and giving items to NPCs, including turn counting
     * and game ending conditions.
     */

    @SimpleTest
    public void moveChangesLocationAndTurn() {
        Location foyer = TestObjects.location("foyer", "Foyer");
        Location library = TestObjects.location("library", "Library");
        foyer.addExit(new Exit("To Library", library, false));

        Game game = new TestGameBuilder()
                .setStart(foyer)
                .addLocation(library)
                .build();

        String message = game.move("To Library");

        Assertions.assertEquals("library", game.getCurrentLocation().getId(),
                "Player should move to library.");
        Assertions.assertEquals(1, game.getTurnCounter().getTurnsTaken(),
                "Turn counter should increment after moving.");
        Assertions.assertTrue(message.contains("You move to Library"),
                "Move message should mention destination.");
    }

    @SimpleTest
    public void pickUpTransfersItemToInventory() {
        Location foyer = TestObjects.location("foyer", "Foyer");
        Item candle = TestObjects.portableItem("candle", "Candle");
        foyer.addItem(candle);

        Game game = new TestGameBuilder()
                .setStart(foyer)
                .addItem(candle)
                .build();

        game.pickUp("Candle");

        Assertions.assertNull(foyer.findItemByName("Candle"),
                "Item should be removed from the room.");
        Assertions.assertNotNull(game.getPlayer().getInventory().findItemByName("Candle"),
                "Item should be in inventory.");
    }

    @SimpleTest
    public void enteringEndingLocationEndsGame() {
        Location foyer = TestObjects.location("foyer", "Foyer");
        Location exit = TestObjects.endingLocation("exit", "Exit", "VICTORY");
        foyer.addExit(new Exit("Leave", exit, false));

        Game game = new TestGameBuilder()
                .setStart(foyer)
                .addLocation(exit)
                .build();

        game.move("Leave");

        Assertions.assertTrue(game.isGameOver(), "Game should be over on ending location.");
        Assertions.assertEquals("VICTORY", game.getEndingType(),
                "Ending type should be taken from location.");
    }

    @SimpleTest
    public void useItemConsumesWhenRuleRequires() {
        Location foyer = TestObjects.location("foyer", "Foyer");
        Item key = TestObjects.portableItem("key", "Key");
        Item lock = TestObjects.staticItem("lock", "Lock");
        foyer.addObject(lock);

        Game game = new TestGameBuilder()
                .setStart(foyer)
                .addItem(key)
                .addItem(lock)
                .build();
        game.getPlayer().getInventory().addItem(key);

        StubRuleEngine engine = new StubRuleEngine();
        engine.setUseResult(new RuleResult(true, true, false, null, "Unlocked"));

        game.useItemOn("Key", "Lock", engine);

        Assertions.assertNull(game.getPlayer().getInventory().findItemById("key"),
                "Consumed item should be removed from inventory.");
    }

    @SimpleTest
    public void giveItemCanTriggerEnding() {
        Location foyer = TestObjects.location("foyer", "Foyer");
        NPC ghost = new NPC("ghost", "Ghost", TestObjects.simpleDialogue("g1", "Boo"));
        foyer.addNpc(ghost);
        Item gem = TestObjects.portableItem("gem", "Gem");

        Game game = new TestGameBuilder()
                .setStart(foyer)
                .addNpc(ghost)
                .addItem(gem)
                .build();
        game.getPlayer().getInventory().addItem(gem);

        StubRuleEngine engine = new StubRuleEngine();
        engine.setGiveResult(new RuleResult(true, true, true, "ALLY", "Ghost ascends"));

        game.giveItemTo("Gem", "Ghost", engine);

        Assertions.assertTrue(game.isGameOver(), "Give action should end the game.");
        Assertions.assertEquals("ALLY", game.getEndingType(), "Ending type should come from rule result.");
    }

    private static class StubRuleEngine extends RuleEngine {
        private RuleResult useResult = RuleResult.noRule("No rule");
        private RuleResult giveResult = RuleResult.noRule("No rule");

        StubRuleEngine() {
            super(new GameData());
        }

        void setUseResult(RuleResult result) {
            this.useResult = result;
        }

        void setGiveResult(RuleResult result) {
            this.giveResult = result;
        }

        @Override
        public RuleResult applyUseRule(Game game, Item item, GameObject target) {
            return useResult;
        }

        @Override
        public RuleResult applyGiveRule(Game game, Item item, NPC npc) {
            return giveResult;
        }
    }
}
