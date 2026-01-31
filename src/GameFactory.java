import java.util.HashMap;
import java.util.Map;

/**
 * Factory class for constructing a fully wired Game instance
 * from raw GameData.
 * This class is responsible for:
 *   Creating all Location, Item and NPC} objects
 *   Linking items to locations
 *   Building DialogueTree instances and attaching them to NPCs
 *   Creating and connecting Exit objects between locations
 *   Setting up the TurnCounter, Inventory, and User
 */
public final class GameFactory 
{

    /**
     * Private constructor to prevent instantiation.
     * This is a purely static utility/factory class.
     */
    private GameFactory() {}

    /**
     * Builds a Game instance from the given GameData.
     * The method performs several steps:
     *   Create all locations and store them in a map.
     *   Create all items and store them in a map.
     *   Place items into their specified locations.
     *   Build dialogue trees and attach them to NPCs.
     *   Place NPCs into their specified locations.
     *   Create and connect exits between locations.
     *   Initialize a TurnCounter, Inventory, and User.
     *   Resolve and validate the start location.
     *
     * @param data the source game data
     * @return a fully initialized Game ready to be played
     * @throws IllegalStateException if the start location cannot be found
     */
    public static Game fromData(GameData data) 
    {
        Map<String, Location> locations = new HashMap<>();
        Map<String, Item> items = new HashMap<>();
        Map<String, NPC> npcs = new HashMap<>();

        // --- Create locations ---
        for (LocationData ld : data.locations) 
        {
            Location loc = new Location(
                    ld.id,
                    ld.name,
                    ld.description,
                    ld.backgroundImage,
                    ld.isEnding,
                    ld.endingType
            );
            locations.put(ld.id, loc);
        }

        // --- Create items ---
        for (ItemData id : data.items) 
        {
            Item item = new Item(
                    id.id,
                    id.name,
                    id.description,
                    id.portable,
                    id.attributes
            );
            items.put(id.id, item);
        }

        // --- Place items into locations ---
        for (LocationData ld : data.locations) 
        {
            if (ld.objectIds != null) 
            {
                Location loc = locations.get(ld.id);

                for (String itemId : ld.objectIds) 
                {
                    Item item = items.get(itemId);

                    if (item != null) 
                    {
                        loc.addItem(item);
                    }
                }
            }
        }

        // --- Build dialogue trees ---
        Map<String, DialogueTree> dialogueTrees = new HashMap<>();

        if (data.dialogueTrees != null) 
        {
            for (DialogueTreeData dtd : data.dialogueTrees) 
            {
                DialogueTree tree = DialogueTree.fromData(dtd);
                dialogueTrees.put(dtd.id, tree);
            }
        }

        // --- Create NPCs with their dialogue trees ---
        if (data.npcs != null) 
        {
            for (NpcData nd : data.npcs) 
            {
                DialogueTree tree = dialogueTrees.get(nd.dialogueTreeId);
                NPC npc = new NPC(nd.id, nd.name, tree);
                npcs.put(nd.id, npc);
            }
        }

        // --- Place NPCs into locations ---
        if (data.npcs != null) 
        {
            for (NpcData nd : data.npcs) 
            {
                Location loc = locations.get(nd.locationId);
                NPC npc = npcs.get(nd.id);

                if (loc != null && npc != null) 
                {
                    loc.addNpc(npc);
                }
            }
        }

        // --- Create exits between locations ---
        for (LocationData ld : data.locations) 
        {
            Location loc = locations.get(ld.id);

            if (ld.exits != null) 
            {
                for (ExitData ed : ld.exits) 
                {
                    Location target = locations.get(ed.targetLocationId);

                    if (target != null) 
                    {
                        loc.addExit(new Exit(ed.label, target, ed.requiresUnlock));
                    }
                }
            }
        }

        // --- Create player, inventory, and turn counter ---
        TurnCounter turnCounter = new TurnCounter(0, data.turnLimit);
        Inventory inventory = new Inventory();
        User user = new User("Player", inventory);

        // --- Resolve and validate start location ---
        Location start = locations.get(data.startLocationId);

        if (start == null) 
        {
            throw new IllegalStateException("Start location not found: " + data.startLocationId);
        }

        return new Game(locations, items, npcs, user, turnCounter, start);
    }
}