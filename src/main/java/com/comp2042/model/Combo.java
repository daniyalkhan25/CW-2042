package com.comp2042.model;

/**
 * Combo streak: eating coins quickly one after another raises a points multiplier
 * (x2, x3, up to x4). If the snake takes too long to reach the next coin, the combo is lost.
 * Like DoublePoints, the timer counts snake moves, so pausing the game pauses it too.
 */
public class Combo {

    /** How many moves the snake has to reach the next coin. */
    public static final int WINDOW = 30;

    /** The highest multiplier a combo can reach. */
    public static final int MAX = 4;

    private int streak = 0;
    private int movesLeft = 0;

    /**
     * Called every time a coin is eaten. Raises the combo if the last coin was eaten
     * recently, otherwise starts a new streak. The window then starts again.
     *
     * @return true if this coin made the combo x2 or higher
     */
    public boolean hit() {
        if (movesLeft > 0) {
            streak = Math.min(streak + 1, MAX);
        } else {
            streak = 1;
        }
        movesLeft = WINDOW;
        return streak >= 2;
    }

    /** Counts down one move. When the window runs out, the combo is lost. */
    public void tick() {
        if (movesLeft > 0) {
            movesLeft--;
            if (movesLeft == 0) {
                streak = 0;
            }
        }
    }

    /** Returns true while the combo is x2 or higher. */
    public boolean isActive() {
        return streak >= 2;
    }

    /** Returns how many moves are left to reach the next coin. */
    public int getMovesLeft() {
        return movesLeft;
    }

    /** Returns the current multiplier: 1 with no combo, up to MAX. */
    public int getMultiplier() {
        return Math.max(streak, 1);
    }

    /** Ends the combo straight away. */
    public void reset() {
        streak = 0;
        movesLeft = 0;
    }
}