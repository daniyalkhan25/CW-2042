package com.comp2042.model;

import java.awt.Point;
import java.util.Random;

import javafx.scene.image.Image;

/** A normal red coin worth 5 points. The special coins extend this class. */
public class Coin {
    private Point pos;
    private Image image = new Image("resources/views/res/redcoin.png");

    /** Places the coin on a random free cell (not on the snake or an obstacle). */
    public Coin(int x, int y, Snake snek, Obstacle obstacle) {
        int tx;
        int ty;
        do {
            Random rnd = new Random();

            tx = rnd.nextInt(x);
            ty = rnd.nextInt(y);
            pos = new Point(tx, ty);
        } while (snek.getHead().equals(pos) || snek.getBody().contains(pos) || obstacle.getObstacles().contains(pos));
    }

    public Point getPos() {
        return new Point(pos);
    }

    /** @return the points this coin is worth before any bonuses */
    public int getPoints() {
        int points = 5;
        return points;
    }

    public Image getImage() {
        return image;
    }
}
