package com.comp2042.model;

/**
 * Double points power-up: while it is active, coins are worth twice as much.
 * The timer counts snake moves, not seconds, so pausing the game pauses it too.
 */
public class DoublePoints {

    /** How many snake moves the power-up lasts. */
    public static final int DURATION = 40;

    private int movesLeft = 0;

    /** Starts the power-up, or restarts the timer if it is already running. */
    public void activate() {
        movesLeft = DURATION;
    }

    /** Counts down one move. Called once every time the snake moves. */
    public void tick() {
        if (movesLeft > 0) {
            movesLeft--;
        }
    }

    /** Returns true while the power-up is running. */
    public boolean isActive() {
        return movesLeft > 0;
    }

    /** Returns how many moves are left before it runs out. */
    public int getMovesLeft() {
        return movesLeft;
    }

    /** Returns 2 while active, otherwise 1. Coin points are multiplied by this. */
    public int getMultiplier() {
        return isActive() ? 2 : 1;
    }

    /** Turns the power-up off straight away. */
    public void reset() {
        movesLeft = 0;
    }
}