package com.comp2042.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DoublePointsTest {

    private DoublePoints doublePoints;

    @BeforeEach
    void setUp() {
        doublePoints = new DoublePoints();
    }

    @Test
    void startsOff() {
        assertFalse(doublePoints.isActive());
        assertEquals(1, doublePoints.getMultiplier());
    }

    @Test
    void activateDoublesPoints() {
        doublePoints.activate();
        assertTrue(doublePoints.isActive());
        assertEquals(2, doublePoints.getMultiplier());
        assertEquals(DoublePoints.DURATION, doublePoints.getMovesLeft());
    }

    @Test
    void lastsExactlyDurationMoves() {
        // Boundary: still on one move before the end, off exactly at the end.
        doublePoints.activate();
        for (int i = 0; i < DoublePoints.DURATION - 1; i++) {
            doublePoints.tick();
        }
        assertTrue(doublePoints.isActive());
        doublePoints.tick();
        assertFalse(doublePoints.isActive());
        assertEquals(1, doublePoints.getMultiplier());
    }

    @Test
    void tickWhenOffDoesNotGoNegative() {
        doublePoints.tick();
        assertEquals(0, doublePoints.getMovesLeft());
    }

    @Test
    void activatingAgainRestartsTimer() {
        doublePoints.activate();
        doublePoints.tick();
        doublePoints.tick();
        doublePoints.activate();
        assertEquals(DoublePoints.DURATION, doublePoints.getMovesLeft());
    }

    @Test
    void resetTurnsItOff() {
        doublePoints.activate();
        doublePoints.reset();
        assertFalse(doublePoints.isActive());
    }
}