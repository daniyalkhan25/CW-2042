package com.comp2042.model;
import javafx.scene.input.KeyCode;

/** The four ways the snake can move, with the x/y step and sprite angle for each. */
public enum Direction {
    UP(0, -1, 0),
    DOWN(0, 1, 180),
    LEFT(-1, 0, 270),
    RIGHT(1, 0, 90);

    private final int dx;
    private final int dy;
    private final int angle;

    Direction(int dx, int dy, int angle) {
        this.dx = dx;
        this.dy = dy;
        this.angle = angle;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    /** @return the rotation in degrees for the head sprite */
    public int getAngle() {
        return angle;
    }

    /** @return true if the two directions point opposite ways (a 180° turn) */
    public boolean isOpposite(Direction other) {
        return dx == -other.dx && dy == -other.dy;
    }

    /** @return the direction for an arrow key, or null for any other key */
    public static Direction fromKey(KeyCode key) {
        switch (key) {
            case UP:    return UP;
            case DOWN:  return DOWN;
            case LEFT:  return LEFT;
            case RIGHT: return RIGHT;
            default:    return null;
        }
    }

    
}
