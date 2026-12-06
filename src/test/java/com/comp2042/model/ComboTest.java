package com.comp2042.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ComboTest {

    private Combo combo;

    @BeforeEach
    void setUp() {
        combo = new Combo();
    }

    @Test
    void startsWithNoCombo() {
        assertFalse(combo.isActive());
        assertEquals(1, combo.getMultiplier());
        assertEquals(0, combo.getMovesLeft());
    }

    @Test
    void firstCoinStartsStreakButNoBonus() {
        assertFalse(combo.hit());
        assertEquals(1, combo.getMultiplier());
        assertEquals(Combo.WINDOW, combo.getMovesLeft());
    }

    @Test
    void secondQuickCoinGivesTimesTwo() {
        combo.hit();
        combo.tick();
        assertTrue(combo.hit());
        assertEquals(2, combo.getMultiplier());
        assertTrue(combo.isActive());
    }

    @Test
    void multiplierStopsAtMax() {
        for (int i = 0; i < 10; i++) {
            combo.hit();
        }
        assertEquals(Combo.MAX, combo.getMultiplier());
    }

    @Test
    void comboLostWhenWindowRunsOut() {
        combo.hit();
        combo.hit();
        for (int i = 0; i < Combo.WINDOW; i++) {
            combo.tick();
        }
        assertFalse(combo.isActive());
        assertEquals(1, combo.getMultiplier());
    }

    @Test
    void coinAfterWindowStartsNewStreak() {
        combo.hit();
        combo.hit();
        for (int i = 0; i < Combo.WINDOW; i++) {
            combo.tick();
        }
        assertFalse(combo.hit());
        assertEquals(1, combo.getMultiplier());
    }

    @Test
    void eatingCoinRestartsWindow() {
        combo.hit();
        for (int i = 0; i < 10; i++) {
            combo.tick();
        }
        combo.hit();
        assertEquals(Combo.WINDOW, combo.getMovesLeft());
    }

    @Test
    void resetEndsComboStraightAway() {
        combo.hit();
        combo.hit();
        combo.reset();
        assertFalse(combo.isActive());
        assertEquals(1, combo.getMultiplier());
        assertEquals(0, combo.getMovesLeft());
    }
}