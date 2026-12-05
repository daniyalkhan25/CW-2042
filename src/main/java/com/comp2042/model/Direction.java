package com.comp2042.model;
import javafx.scene.input.KeyCode;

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

    
    public int getAngle() {
        return angle;
    }

    
    public boolean isOpposite(Direction other) {
        return dx == -other.dx && dy == -other.dy;
    }

    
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
