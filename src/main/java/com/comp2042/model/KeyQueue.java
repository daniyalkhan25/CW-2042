package com.comp2042.model;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Stores up to 2 arrow-key presses so quick turns aren't lost between moves.
 * Ignores presses that repeat the last direction or reverse into the snake.
 */
public class KeyQueue {
    private static final int MAX_QUEUED = 2;

    private final Deque<Direction> queue = new ArrayDeque<>();
    private Direction current;

    public KeyQueue(Direction start) {
        current = start;
    }

    /**
     * Queues a direction if it is a valid turn.
     *
     * @param dir the direction pressed
     * @return true if it was queued
     */
    public boolean add(Direction dir) {
        if (dir == null || queue.size() >= MAX_QUEUED) return false;

        Direction last = queue.isEmpty() ? current : queue.peekLast();
        if (dir == last || dir.isOpposite(last)) return false;

        queue.addLast(dir);
        return true;
    }

    /** @return the next queued direction, or the current one if nothing is queued */
    public Direction next() {
        if (!queue.isEmpty()) {
            current = queue.pollFirst();
        }
        return current;
    }

    public Direction getCurrent() {
        return current;
    }

    public int size() {
        return queue.size();
    }

    /** Clears the queue and sets the starting direction. */
    public void reset(Direction start) {
        queue.clear();
        current = start;
    }
}