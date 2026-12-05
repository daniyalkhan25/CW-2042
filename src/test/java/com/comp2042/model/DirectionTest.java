package com.comp2042.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import javafx.scene.input.KeyCode;

/** Tests for the Direction enum. */
class DirectionTest {

    @Test
    void oppositesAreDetected() {
        assertTrue(Direction.UP.isOpposite(Direction.DOWN));
        assertTrue(Direction.DOWN.isOpposite(Direction.UP));
        assertTrue(Direction.LEFT.isOpposite(Direction.RIGHT));
        assertTrue(Direction.RIGHT.isOpposite(Direction.LEFT));
    }

    @Test
    void turnsAreNotOpposites() {
        assertFalse(Direction.UP.isOpposite(Direction.LEFT));
        assertFalse(Direction.UP.isOpposite(Direction.RIGHT));
        assertFalse(Direction.LEFT.isOpposite(Direction.DOWN));
    }

    @Test
    void sameDirectionIsNotOpposite() {
        assertFalse(Direction.LEFT.isOpposite(Direction.LEFT));
    }

    @Test
    void arrowKeysMapToDirections() {
        assertEquals(Direction.UP, Direction.fromKey(KeyCode.UP));
        assertEquals(Direction.DOWN, Direction.fromKey(KeyCode.DOWN));
        assertEquals(Direction.LEFT, Direction.fromKey(KeyCode.LEFT));
        assertEquals(Direction.RIGHT, Direction.fromKey(KeyCode.RIGHT));
    }

    @Test
    void otherKeysGiveNull() {
        assertNull(Direction.fromKey(KeyCode.P));
        assertNull(Direction.fromKey(KeyCode.SPACE));
    }

    @Test
    void stepsMoveOneSquare() {
        assertEquals(-1, Direction.LEFT.getDx());
        assertEquals(0, Direction.LEFT.getDy());
        assertEquals(1, Direction.DOWN.getDy());
    }
}
