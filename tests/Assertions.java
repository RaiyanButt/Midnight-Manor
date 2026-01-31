public final class Assertions {

    private Assertions() {}

    public static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null && actual == null) return;
        if (expected != null && expected.equals(actual)) return;
        fail(message + " Expected: " + expected + ", but was: " + actual);
    }

    public static void assertTrue(boolean condition, String message) {
        if (!condition) {
            fail(message);
        }
    }

    public static void assertFalse(boolean condition, String message) {
        if (condition) {
            fail(message);
        }
    }

    public static void assertNotNull(Object value, String message) {
        if (value == null) {
            fail(message);
        }
    }

    public static void assertNull(Object value, String message) {
        if (value != null) {
            fail(message + " Expected null but was " + value);
        }
    }

    private static void fail(String message) {
        throw new AssertionError(message);
    }
}
