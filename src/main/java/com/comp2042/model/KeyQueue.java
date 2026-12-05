package com.comp2042.model;

import java.util.ArrayDeque;
import java.util.Deque;
public class KeyQueue {
    private static final int MAX_QUEUED = 2;

    private final Deque<Direction> queue = new ArrayDeque<>();
    private Direction current;

    public KeyQueue(Direction start) {
        current = start;
    }

    public boolean add(Direction dir) {
        if (dir == null || queue.size() >= MAX_QUEUED) return false;

        Direction last = queue.isEmpty() ? current : queue.peekLast();
        if (dir == last || dir.isOpposite(last)) return false;

        queue.addLast(dir);
        return true;
    }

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

    public void reset(Direction start) {
        queue.clear();
        current = start;
    }
}