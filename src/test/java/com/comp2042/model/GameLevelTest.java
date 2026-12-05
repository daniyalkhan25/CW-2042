package com.comp2042.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Tests for moving through the levels in Game. */
class GameLevelTest {

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game(20, 20, false, 'N');
    }

    private void eatCoins(int count) {
        for (int i = 0; i < count; i++) {
            game.incScore();
        }
    }

    @Test
    void startsOnLevelOne() {
        assertEquals(1, game.getLevelNumber());
        assertEquals("Meadow", game.getLevel().getName());
    }

    @Test
    void levelNotCompleteOneCoinShort() {
        // Boundary: Meadow needs 8 coins.
        eatCoins(7);
        assertFalse(game.levelComplete());
    }

    @Test
    void levelCompleteAtTarget() {
        eatCoins(8);
        assertTrue(game.levelComplete());
    }

    @Test
    void nextLevelStartsCoinsAgain() {
        eatCoins(8);
        game.nextLevel();
        assertEquals("Beach", game.getLevel().getName());
        assertFalse(game.levelComplete(), "coin count should start again on a new level");
    }

    @Test
    void pointsCarryOverToNextLevel() {
        game.addPoints(40);
        game.nextLevel();
        assertEquals(40, game.getScorePoints());
    }

    @Test
    void speedRisesWithLevel() {
        double before = game.getSpeed();
        game.nextLevel();
        assertTrue(game.getSpeed() > before);
    }

    @Test
    void finishingTheLastLevelWinsTheGame() {
        game.nextLevel();
        game.nextLevel();
        game.nextLevel();
        assertFalse(game.hasNextLevel(), "Ice is the last level");
        eatCoins(14);
        assertFalse(game.gameWon(), "one coin short of Ice's target");
        eatCoins(1);
        assertTrue(game.gameWon());
    }

    @Test
    void finishingAnEarlierLevelDoesNotWin() {
        eatCoins(8);
        assertFalse(game.gameWon());
    }

    @Test
    void resetGoesBackToLevelOne() {
        game.nextLevel();
        game.nextLevel();
        game.resetScore();
        assertEquals(1, game.getLevelNumber());
    }
}