package com.comp2042.model;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javafx.scene.paint.Color;

/** All the blocked cells on the board: a level's walls plus obstacles added by the silver coin. */
public class Obstacle {
    private Color color = Color.BLACK;
    private ArrayList<Point> obstacles = new ArrayList<>();
    private int x;
    private int y;

    public Obstacle(int x, int y) {
       this.x = x;
       this.y = y;
    }

    /**
     * Adds random obstacles away from the snake's head, the coin and other obstacles.
     * Stops adding once there are more than 50.
     *
     * @param amount how many to add
     */
    public void newObstacles(Snake snek, Coin coin, int amount) {
        if (obstacles.size() > 50) {
            return;
        }
        Random rnd = new Random();
        Point p;
        for (int i=0; i<amount; i++) {
            do {
                p = new Point(rnd.nextInt(x), rnd.nextInt(y));
            } while (coin.getPos().equals(p) || snek.getBody().contains(p) || snek.getHead().equals(p) || obstacles.contains(p) || p.distance(snek.getHead()) < 3);
            
            obstacles.add(p);
        }
    }

    public Color getColor() {
        return color;
    }

    public ArrayList<Point> getObstacles() {
        return obstacles;
    }

    /** Removes every obstacle and wall. */
    public void reset() {
        obstacles.clear();
    }

    /** Adds a level's walls to the obstacles. */
    public void addAll(List<Point> points) {
        obstacles.addAll(points);
    }
}

