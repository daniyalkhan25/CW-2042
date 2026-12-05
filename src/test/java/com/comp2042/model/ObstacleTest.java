package com.comp2042.model;

import java.awt.Point;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;


class ObstacleTest {

    private static final int WIDTH = 10;
    private static final int HEIGHT = 10;
    private static final int AMOUNT = 20;

    private Obstacle obstacle;
    private Snake snake;
    private Coin coin;

    @BeforeAll
    static void startJavaFX() {
        JavaFXTestSupport.startJavaFX();
    }

    @BeforeEach 
    void setUp() {
        obstacle = new Obstacle(WIDTH, HEIGHT);
        snake = new Snake(WIDTH, HEIGHT, false, obstacle);
        coin = new Coin(WIDTH, HEIGHT, snake, obstacle);
        obstacle.newObstacles(snake, coin, AMOUNT);
    }

    @RepeatedTest(50)
    void obstaclesStayInsideGrid() {
        for (Point p: obstacle.getObstacles()) {
            assertTrue(p.x >= 0 && p.x <WIDTH, "x out of grid: " + p);
            assertTrue(p.y >= 0 && p.y <HEIGHT, "y out of grid: " + p);
        }
    }

    @RepeatedTest(50)
    void noTwoObstaclesOnSameSquare() {
        List<Point> list = obstacle.getObstacles();
        assertEquals(list.size(), new HashSet<>(list).size());

    }
    
    @RepeatedTest(50)
    void safeZoneAroundHead() {

        for (Point p : obstacle.getObstacles()) {
            assertTrue(p.distance(snake.getHead()) >= 3, "too close to head: " + p);
        }
    }

    @RepeatedTest(50)
    void notOnSnakeOrCoin() {
        for (Point p : obstacle.getObstacles()) {
            assertFalse(snake.getBody().contains(p), "on snake body: " + p);
            assertFalse(coin.getPos().equals(p), "on coin: " + p);

        }
    }

    @Test
    void placesRequestedAmount() {
        assertEquals(AMOUNT, obstacle.getObstacles().size());
    }

    @Test 
    void resetClearObstacles() {
        obstacle.reset();
        assertTrue(obstacle.getObstacles().isEmpty());
    }
}
