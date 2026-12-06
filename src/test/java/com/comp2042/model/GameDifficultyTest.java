package com.comp2042.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/** Tests that every difficulty, valid or not, gives the snake a speed. */

class GameDifficultyTest {

    // Speeds are doubles, so compare them with a small tolerance.


    private static final double DELTA = 0.0001;

    @Test
    void easyIsSlowWithNoBorder() {
        Game game = new Game(10, 10, false, 'E');
        assertEquals(6.5, game.getSpeed(), DELTA);
        assertTrue(game.isNoBorder());
    }

    @Test
    void normalIsSlowWithBorder() {
        Game game = new Game(10, 10, false, 'N');
        assertEquals(7.5, game.getSpeed(), DELTA);
        assertFalse(game.isNoBorder());
    }

    @Test
    void hardIsFastWithBorder() {
        Game game = new Game(10, 10, false, 'H');
        assertEquals(11, game.getSpeed(), DELTA);
        assertFalse(game.isNoBorder());
    }

    @Test
    void unknownDifficultyFallsBackToNormal() {
        // Before the fix, speed stayed 0 and the snake never moved.
        Game game = new Game(10, 10, false, 'X');
        assertEquals(7.5, game.getSpeed(), DELTA);
        assertFalse(game.isNoBorder());
    }

    @Test
    void lowercaseDifficultyFallsBackToNormal() {
        // 'n' is not 'N', so it is treated as unknown.
        Game game = new Game(10, 10, false, 'n');
        assertEquals(7.5, game.getSpeed(), DELTA);
        assertFalse(game.isNoBorder());
    }
}


    

