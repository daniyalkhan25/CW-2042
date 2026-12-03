package com.comp2042;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javafx.scene.input.KeyCode;


class KeyQueueTest {

    private KeyQueue queue;

    @BeforeEach
    void setUp() {
        
        queue = new KeyQueue(KeyCode.LEFT);
    }

    @Test
    void twoQuickTurnsAreBothKept() {
        
        assertTrue(queue.add(KeyCode.UP));
        assertTrue(queue.add(KeyCode.RIGHT));
        assertEquals(KeyCode.UP, queue.next(), "first tick uses the first key");
        assertEquals(KeyCode.RIGHT, queue.next(), "second tick uses the second key");
    }

    @Test
    void keepsDirectionWhenNothingPressed() {
        assertEquals(KeyCode.LEFT, queue.next());
        assertEquals(KeyCode.LEFT, queue.next());
    }

    @Test
    void reversalIsIgnored() {
        assertFalse(queue.add(KeyCode.RIGHT), "moving left, so right is a reversal");
        assertEquals(KeyCode.LEFT, queue.next());
    }

    @Test
    void reversalCheckedAgainstLastQueuedKey() {
        queue.add(KeyCode.UP);
        assertFalse(queue.add(KeyCode.DOWN), "down reverses the queued up");
        assertTrue(queue.add(KeyCode.RIGHT), "right is fine after the queued up");
    }

    @Test
    void sameDirectionTwiceIsIgnored() {
        assertFalse(queue.add(KeyCode.LEFT), "already moving left");
        queue.add(KeyCode.UP);
        assertFalse(queue.add(KeyCode.UP), "up is already queued");
        assertEquals(1, queue.size());
    }

    @Test
    void nonArrowKeysAreIgnored() {
        assertFalse(queue.add(KeyCode.P));
        assertFalse(queue.add(KeyCode.SPACE));
        assertEquals(0, queue.size());
    }

    @Test
    void queueStopsAtTwoKeys() {
        // Boundary: 2 is allowed, the 3rd is not.
        assertTrue(queue.add(KeyCode.UP));
        assertTrue(queue.add(KeyCode.RIGHT));
        assertFalse(queue.add(KeyCode.DOWN), "queue is full");
        assertEquals(2, queue.size());
    }

    @Test
    void resetEmptiesQueueAndSetsDirection() {
        queue.add(KeyCode.UP);
        queue.add(KeyCode.RIGHT);
        queue.reset(KeyCode.LEFT);
        assertEquals(0, queue.size());
        assertEquals(KeyCode.LEFT, queue.next());
    }
}

