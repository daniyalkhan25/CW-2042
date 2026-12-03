package com.comp2042;

import java.util.ArrayDeque;
import java.util.Deque;

import javafx.scene.input.KeyCode;


public class KeyQueue {
    private static final int MAX_QUEUED = 2;

    private final Deque<KeyCode> queue = new ArrayDeque<>();
    private KeyCode current;

    public KeyQueue(KeyCode start) {
        current = start;
    }

    /**
     * Adds a key press to the queue.
     * Ignores non-arrow keys, repeats of the same direction, reversals, and presses when the queue is full.
     * @param key the key that was pressed
     * @return true if the key was added
     */
    public boolean add(KeyCode key) {
        if (!isDirection(key) || queue.size() >= MAX_QUEUED) return false;

        // Compare against the last queued direction, or the current one if the queue is empty.
        KeyCode last = queue.isEmpty() ? current : queue.peekLast();
        if (key == last || isOpposite(key, last)) return false;

        queue.addLast(key);
        return true;
    }

    /**
     * Moves to the next queued direction, if there is one. Called once per tick.
     * @return the direction the snake should move in this tick
     */
    public KeyCode next() {
        if (!queue.isEmpty()) {
            current = queue.pollFirst();
        }
        return current;
    }

    public KeyCode getCurrent() {
        return current;
    }

    public int size() {
        return queue.size();
    }

    /** Empties the queue and sets the starting direction, for a new game. */
    public void reset(KeyCode start) {
        queue.clear();
        current = start;
    }

    private static boolean isDirection(KeyCode key) {
        return key == KeyCode.LEFT || key == KeyCode.RIGHT || key == KeyCode.UP || key == KeyCode.DOWN;
    }

    static boolean isOpposite(KeyCode a, KeyCode b) {
        return (a == KeyCode.LEFT && b == KeyCode.RIGHT) || (a == KeyCode.RIGHT && b == KeyCode.LEFT)
            || (a == KeyCode.UP && b == KeyCode.DOWN) || (a == KeyCode.DOWN && b == KeyCode.UP);
    }
}