import java.util.HashMap;
import java.util.Map;

public class TestGameBuilder {
    private final Map<String, Location> locations = new HashMap<>();
    private final Map<String, Item> items = new HashMap<>();
    private final Map<String, NPC> npcs = new HashMap<>();
    private Location start;
    private int turnLimit = 20;

    public TestGameBuilder addLocation(Location location) {
        locations.put(location.getId(), location);
        if (start == null) {
            start = location;
        }
        return this;
    }

    public TestGameBuilder setStart(Location location) {
        addLocation(location);
        start = location;
        return this;
    }

    public TestGameBuilder addItem(Item item) {
        items.put(item.getId(), item);
        return this;
    }

    public TestGameBuilder addNpc(NPC npc) {
        npcs.put(npc.getId(), npc);
        return this;
    }

    public TestGameBuilder withTurnLimit(int limit) {
        this.turnLimit = limit;
        return this;
    }

    public Game build() {
        if (start == null) {
            throw new IllegalStateException("Start location must be provided.");
        }
        return new Game(
                locations,
                items,
                npcs,
                new User("Tester", new Inventory()),
                new TurnCounter(0, turnLimit),
                start
        );
    }
}
