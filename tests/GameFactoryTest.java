import java.util.Arrays;
import java.util.Collections;

/**
 * Verifies that the GameFactory class correctly wires location, exits, items, and NPCs from GameData into a playable Game instance.
 */

public class GameFactoryTest {

    @SimpleTest
    public void fromDataBuildsPlayableGame() {
        LocationData foyer = new LocationData();
        foyer.id = "foyer";
        foyer.name = "Foyer";
        foyer.description = "Dusty room";
        foyer.backgroundImage = "foyer.png";
        foyer.objectIds = Collections.singletonList("candle");
        foyer.exits = Collections.singletonList(exit("To Basement", "basement", false));

        LocationData basement = new LocationData();
        basement.id = "basement";
        basement.name = "Basement";
        basement.description = "Dark cellar";
        basement.backgroundImage = "basement.png";
        basement.exits = Collections.singletonList(exit("Upstairs", "foyer", false));

        ItemData candle = new ItemData();
        candle.id = "candle";
        candle.name = "Candle";
        candle.description = "Wax candle";
        candle.portable = true;

        DialogueNodeData node = new DialogueNodeData();
        node.id = "start";
        node.text = "Hello";
        node.choices = Collections.emptyList();
        node.endNode = true;

        DialogueTreeData tree = new DialogueTreeData();
        tree.id = "tree1";
        tree.startNodeId = "start";
        tree.nodes = Collections.singletonList(node);

        NpcData ghost = new NpcData();
        ghost.id = "ghost";
        ghost.name = "Ghost";
        ghost.locationId = "foyer";
        ghost.dialogueTreeId = "tree1";

        GameData data = new GameData();
        data.title = "Test Game";
        data.introText = "Intro";
        data.startLocationId = "foyer";
        data.turnLimit = 5;
        data.locations = Arrays.asList(foyer, basement);
        data.items = Collections.singletonList(candle);
        data.dialogueTrees = Collections.singletonList(tree);
        data.npcs = Collections.singletonList(ghost);

        Game game = GameFactory.fromData(data);

        Assertions.assertEquals("foyer", game.getCurrentLocation().getId(),
                "Start location should be foyer.");
        Assertions.assertNotNull(game.getCurrentLocation().findItemByName("candle"),
                "Candle should be placed in starting location.");
        Assertions.assertEquals(1, game.getCurrentLocation().getExits().size(),
                "Foyer should have one exit.");
        Assertions.assertEquals(1, game.getCurrentLocation().getNpcs().size(),
                "Ghost NPC should be present in foyer.");
    }

    private ExitData exit(String label, String targetId, boolean locked) {
        ExitData data = new ExitData();
        data.label = label;
        data.targetLocationId = targetId;
        data.requiresUnlock = locked;
        return data;
    }
}
