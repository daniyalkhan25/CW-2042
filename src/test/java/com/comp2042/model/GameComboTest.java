package com.comp2042.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameComboTest {

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game(20, 20, false, 'N');
    }

    @Test
    void comboMultipliesPoints() {
        game.getCombo().hit();
        game.getCombo().hit();
        game.getCombo().hit();
        game.addPoints(1);
        assertEquals(3, game.getScorePoints());
    }

    @Test
    void comboAndDoublePointsStack() {
        game.getDoublePoints().activate();
        for (int i = 0; i < Combo.MAX; i++) {
            game.getCombo().hit();
        }
        game.addPoints(1);
        assertEquals(8, game.getScorePoints());
    }

    @Test
    void resetScoreEndsCombo() {
        game.getCombo().hit();
        game.getCombo().hit();
        game.resetScore();
        assertFalse(game.getCombo().isActive());
    }

    @Test
    void nextLevelEndsCombo() {
        game.getCombo().hit();
        game.getCombo().hit();
        game.nextLevel();
        assertFalse(game.getCombo().isActive());
    }
}