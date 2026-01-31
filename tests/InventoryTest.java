import java.util.Collections;

/**
 * Verifies that the Inventory class correctly stores items, supports lookup, and removes items cleanly.
 */

public class InventoryTest {

    @SimpleTest
    public void addItemStoresInventoryItem() {
        Inventory inventory = new Inventory();
        Item candle = new Item("candle", "Candle", "Wax candle", true, Collections.emptyList());

        inventory.addItem(candle);

        Assertions.assertEquals(1, inventory.getItems().size(), "Inventory should contain the candle.");
        Assertions.assertNotNull(inventory.findItemByName("candle"), "Item should be retrievable by name.");
    }

    @SimpleTest
    public void addItemIgnoresDuplicates() {
        Inventory inventory = new Inventory();
        Item key = new Item("key", "Key", "Rusty key", true, Collections.emptyList());

        inventory.addItem(key);
        inventory.addItem(key);

        Assertions.assertEquals(1, inventory.getItems().size(), "Duplicate items should not be added.");
    }

    @SimpleTest
    public void removeItemRemovesInventoryItem() {
        Inventory inventory = new Inventory();
        Item map = new Item("map", "Map", "Old map", true, Collections.emptyList());

        inventory.addItem(map);
        inventory.removeItem(map);

        Assertions.assertEquals(0, inventory.getItems().size(), "Inventory should be empty after removal.");
        Assertions.assertEquals(null, inventory.findItemById("map"), "Item should not be found after removal.");
    }
}
