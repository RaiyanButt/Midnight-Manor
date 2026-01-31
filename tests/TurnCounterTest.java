public class TurnCounterTest {

    /**
     * This unit test checks that increments work and the game over condition is triggered correctly.
     */
    @SimpleTest
    public void incrementAdvancesTurn() {
        TurnCounter counter = new TurnCounter(0, 10);

        counter.increment();
        counter.increment();

        Assertions.assertEquals(2, counter.getTurnsTaken(), "Turn counter should increment.");
    }

    @SimpleTest
    public void gameOverTriggeredAtLimit() {
        TurnCounter counter = new TurnCounter(0, 2);

        counter.increment();
        Assertions.assertFalse(counter.isGameOver(), "Should not be over before reaching limit.");

        counter.increment();
        Assertions.assertTrue(counter.isGameOver(), "Should be over at limit.");
    }
}
