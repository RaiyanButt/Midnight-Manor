/**
 * Tracks the number of turns taken in the game and enforces a turn limit.
 * A TurnCounter keeps a running total of turns and can report when
 * the maximum allowed number of turns has been reached.
 */
public class TurnCounter 
{
    /**
     * Number of turns taken so far.
     */
    private int turnsTaken;

    /**
     * Maximum number of turns allowed before the game ends.
     */
    private final int turnLimit;

    /**
     * Creates a new turn counter.
     *
     * @param initialTurns the starting number of turns already taken
     * @param turnLimit    the maximum number of turns allowed
     */
    public TurnCounter(int initialTurns, int turnLimit) 
    {
        this.turnsTaken = initialTurns;
        this.turnLimit = turnLimit;
    }

    /**
     * Increments the number of turns taken by one.
     */
    public void increment() 
    { 
        turnsTaken++; 
    }

    /**
     * Returns the number of turns taken so far.
     *
     * @return the current turn count
     */
    public int getTurnsTaken() 
    { 
        return turnsTaken; 
    }

    /**
     * Returns the maximum number of turns allowed.
     *
     * @return the turn limit
     */
    public int getTurnLimit() 
    { 
        return turnLimit; 
    }

    /**
     * Checks whether the turn limit has been reached or exceeded.
     *
     * @return true if the game should end due to turn limit,
     *         false otherwise
     */
    public boolean isGameOver() 
    { 
        return turnLimit > 0 && turnsTaken >= turnLimit; 
    }
}