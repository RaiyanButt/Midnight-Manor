import java.util.Collections;

public final class TestObjects {

    private TestObjects() {}

    public static Location location(String id, String name) {
        return new Location(
                id,
                name,
                name + " description",
                "test/" + id + ".png",
                false,
                null
        );
    }

    public static Location endingLocation(String id, String name, String endingType) {
        return new Location(
                id,
                name,
                name + " description",
                "test/" + id + ".png",
                true,
                endingType
        );
    }

    public static Item portableItem(String id, String name) {
        return new Item(id, name, name + " description", true, Collections.emptyList());
    }

    public static Item staticItem(String id, String name) {
        return new Item(id, name, name + " description", false, Collections.emptyList());
    }

    public static DialogueTree simpleDialogue(String id, String text) {
        DialogueNode node = new DialogueNode(id, text, Collections.emptyList(), true);
        return new DialogueTree(Collections.singletonMap(id, node), node);
    }
}
