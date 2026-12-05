package com.comp2042.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Point;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Tests for Snake movement, wrapping and collisions. */
class SnakeTest {

    private static final int SIZE = 10;

    @BeforeAll
    static void startJavaFX() {
        JavaFXTestSupport.startJavaFX();
    }

    /** Moves the snake left the given number of times. */
    private void moveLeft(Snake snake, int times) {
        for (int i = 0; i < times; i++) {
            snake.move(Direction.LEFT);
        }
    }

    @Test
    void wrapsToOtherSideWhenNoBorder() {
        // Head starts at (5,5); 6 moves left wraps it to (9,5).
        Obstacle obstacle = new Obstacle(SIZE, SIZE);
        Snake snake = new Snake(SIZE, SIZE, true, obstacle);
        moveLeft(snake, 6);
        assertFalse(snake.getDead());
        assertEquals(new Point(9, 5), snake.getHead());
    }

    @Test
    void diesWhenWrappingOntoObstacle() {
        // Bug #9: the obstacle check used to run before the wrap.
        Obstacle obstacle = new Obstacle(SIZE, SIZE);
        obstacle.getObstacles().add(new Point(9, 5));
        Snake snake = new Snake(SIZE, SIZE, true, obstacle);
        moveLeft(snake, 6);
        assertTrue(snake.getDead());
    }

    @Test
    void headNotDrawnOnObstacleAfterWrapDeath() {
        // The head goes back to where it was, like the other death cases.
        Obstacle obstacle = new Obstacle(SIZE, SIZE);
        obstacle.getObstacles().add(new Point(9, 5));
        Snake snake = new Snake(SIZE, SIZE, true, obstacle);
        moveLeft(snake, 6);
        assertEquals(new Point(0, 5), snake.getHead());
    }

    @Test
    void diesAtWallWhenBordersOn() {
        // With borders on, the 6th move left hits the wall instead of wrapping.
        Obstacle obstacle = new Obstacle(SIZE, SIZE);
        Snake snake = new Snake(SIZE, SIZE, false, obstacle);
        moveLeft(snake, 6);
        assertTrue(snake.getDead());
    }

        @Test
    void bodyDoesNotGrowOnWallDeath() {
        // Bug #21: the tick skips ateCoin() on death, so the body used to keep the extra square.
        Obstacle obstacle = new Obstacle(SIZE, SIZE);
        Snake snake = new Snake(SIZE, SIZE, false, obstacle);
        moveLeft(snake, 5);
        int sizeBefore = snake.getBody().size();

        snake.move(Direction.LEFT); // hits the left wall
        assertTrue(snake.getDead());
        assertEquals(sizeBefore, snake.getBody().size(), "body should not grow when hitting a wall");
    }

    @Test
    void bodyDoesNotGrowOnSelfHit() {
        // Head starts at (5,5). Moving without ateCoin() grows the body, which makes a self-hit easy to set up.
        Obstacle obstacle = new Obstacle(SIZE, SIZE);
        Snake snake = new Snake(SIZE, SIZE, false, obstacle);
        moveLeft(snake, 4);   // head (1,5)
        snake.move(Direction.UP);      // head (1,4)
        snake.move(Direction.RIGHT);      // head (2,4)
        int sizeBefore = snake.getBody().size();

        snake.move(Direction.DOWN);      // head (2,5) is part of the body
        assertTrue(snake.getDead());
        assertEquals(sizeBefore, snake.getBody().size(), "body should not grow when hitting itself");
    }
}
