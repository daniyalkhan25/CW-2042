package com.comp2042.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javafx.scene.input.KeyCode;

/** Tests that quick key presses are queued instead of lost (bug #14). */
class KeyQueueTest {

    private KeyQueue queue;

    @BeforeEach
    void setUp() {
        // The snake starts moving left.
        queue = new KeyQueue(Direction.LEFT);
    }

    @Test
    void twoQuickTurnsAreBothKept() {
        // The bug: the second press used to be thrown away.
        assertTrue(queue.add(Direction.UP));
        assertTrue(queue.add(Direction.RIGHT));
        assertEquals(Direction.UP, queue.next(), "first tick uses the first key");
        assertEquals(Direction.RIGHT, queue.next(), "second tick uses the second key");
    }

    @Test
    void keepsDirectionWhenNothingPressed() {
        assertEquals(Direction.LEFT, queue.next());
        assertEquals(Direction.LEFT, queue.next());
    }

    @Test
    void reversalIsIgnored() {
        assertFalse(queue.add(Direction.RIGHT), "moving left, so right is a reversal");
        assertEquals(Direction.LEFT, queue.next());
    }

    @Test
    void reversalCheckedAgainstLastQueuedKey() {
        queue.add(Direction.UP);
        assertFalse(queue.add(Direction.DOWN), "down reverses the queued up");
        assertTrue(queue.add(Direction.RIGHT), "right is fine after the queued up");
    }

    @Test
    void sameDirectionTwiceIsIgnored() {
        assertFalse(queue.add(Direction.LEFT), "already moving left");
        queue.add(Direction.UP);
        assertFalse(queue.add(Direction.UP), "up is already queued");
        assertEquals(1, queue.size());
    }

    @Test
    void nonArrowKeysAreIgnored() {
        // Non-arrow keys become null in Direction.fromKey, and the queue ignores null.
        assertFalse(queue.add(Direction.fromKey(KeyCode.P)));
        assertFalse(queue.add(Direction.fromKey(KeyCode.SPACE)));
        assertEquals(0, queue.size());
    }

    @Test
    void queueStopsAtTwoKeys() {
        // Boundary: 2 is allowed, the 3rd is not.
        assertTrue(queue.add(Direction.UP));
        assertTrue(queue.add(Direction.RIGHT));
        assertFalse(queue.add(Direction.DOWN), "queue is full");
        assertEquals(2, queue.size());
    }

    @Test
    void resetEmptiesQueueAndSetsDirection() {
        queue.add(Direction.UP);
        queue.add(Direction.RIGHT);
        queue.reset(Direction.LEFT);
        assertEquals(0, queue.size());
        assertEquals(Direction.LEFT, queue.next());
    }
}