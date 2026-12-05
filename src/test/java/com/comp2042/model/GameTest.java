package com.comp2042.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


/** Tests for the win target (maxScore) in Game. */
class GameTest {

    // A 4x4 board has 16 squares; the snake starts on 2, so the win target is 14.
    private Game game;

    @BeforeEach 
    void setUp() {
        game = new Game(4, 4, false, 'N');
    }

    private void scorePoints(int times){
        for (int i=0; i<times; i++){
            game.incScore();
        }
    }

    @Test
    void notWonOneBelowTarget() {
        scorePoints(13);
        assertFalse(game.gameWon());
    }

    @Test 
    void wonExactlyAtTarget() {
        scorePoints(14);
        assertTrue(game.gameWon());
    }

    @Test 
    void obstaclesLowerTargetByExactAmount() {
        // 3 obstacles must lower the target from 14 to 11, not 12.

        game.decMaxScore(3);
        scorePoints(11);
        assertTrue(game.gameWon());
    }

    @Test 
    void obstaclesTargetNotReachedEarly() {
        game.decMaxScore(3);
        scorePoints(10);
        assertFalse(game.gameWon());
    }

    @Test 
    void resetRestoresFullTarget() {
            // after a restart the target must go back to 14.

        game.decMaxScore(3);
        game.resetScore();
        scorePoints(11);
        assertFalse(game.gameWon());
        scorePoints(3);
        assertTrue(game.gameWon());
    
    }
    
}
