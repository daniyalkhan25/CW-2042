package com.comp2042.model;

import java.awt.Point;
import java.util.ArrayList;

import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * The player's snake: its head, body, movement and collisions with walls,
 * obstacles and itself. Also holds the sprites used to draw it.
 */
public class Snake {
    private boolean dead = false;
    private boolean hitObstacle = false;
    private final Point head = new Point();
    private final ArrayList<Point> body = new ArrayList<>();
    private final int gx;
    private final int gy;
    private boolean ignoreBorders = false;
    private boolean noBorder;
    private Obstacle obstacle;
    private Image imgInputHead = new Image("resources/views/res/snakehead.png");
    private ImageView imageHead = new ImageView(imgInputHead);
    private Image imgInputBody = new Image("resources/views/res/snakebody.png");
    private ImageView imageBody = new ImageView(imgInputBody);
    private Image imgInputTurn = new Image("resources/views/res/snaketurnleft.png");
    private ImageView imageTurn = new ImageView(imgInputTurn);
    private Image imgInputTail = new Image("resources/views/res/snaketail.png");
    private ImageView imageTail = new ImageView(imgInputTail);
    private int snakeDir = 270;

    /**
     * Creates a two-cell snake in the middle of the board, facing left.
     *
     * @param x        board width in cells
     * @param y        board height in cells
     * @param noBorder true if the snake wraps around the edges instead of dying
     * @param obstacle the walls and obstacles the snake can crash into
     */
    public Snake(int x, int y, boolean noBorder, Obstacle obstacle) {
        this.obstacle = obstacle;
        this.noBorder = noBorder;
        this.head.setLocation(x / 2, y / 2);
        this.body.add(new Point(x / 2 + 1, y / 2));
        this.gx = x;
        this.gy = y;
    }

    /**
     * Moves the head one cell and checks for crashes into the border,
     * an obstacle or the snake's own body.
     *
     * @param dir the direction to move in
     */
    public void move(Direction dir) {
        body.add(new Point(head));
        snakeDir = dir.getAngle();
        head.translate(dir.getDx(), dir.getDy());

        if (borderControl()) {
            if (ignoreBorders || noBorder) {
                head.setLocation((head.x + gx) % gx, (head.y + gy) % gy);
            } else {
                head.translate(-dir.getDx(), -dir.getDy());
                dead = true;
            }
        }

        if (!dead && obstacle.getObstacles().contains(head)) {
            head.setLocation(body.get(body.size() - 1));
            dead = true;
            hitObstacle = true;
        }

        if (body.size() > 4 && hitSelf() && !body.get(0).equals(head)) {
            dead = true;
        }

        if (dead) {
            if (head.equals(body.get(body.size() - 1))){
                body.remove(body.size() - 1);
            } else {
                body.remove(0);
            }
        }
    }

    /** @return 270 if this body part lies horizontally, otherwise 0 (used to rotate the sprite) */
    public int getBodyDir(int bodyCount) {
        if (bodyCount == 0) {
            return 0;
        } else if (body.get(bodyCount).getY() == body.get(bodyCount - 1).getY()) {
            return 270;
        } else {
            return 0;
        }
    }

    /**
     * Checks whether the head is on the coin. If not, the tail moves up so the
     * snake keeps the same length; if so, the snake grows by one.
     *
     * @param coin the coin on the board
     * @return true if the coin was eaten
     */
    public boolean ateCoin(Coin coin) {
        if (!head.equals(coin.getPos())) {
            body.remove(0);
        }
        return head.equals(coin.getPos());
    }

    private boolean borderControl() {
        return head.getX() < 0 || head.getY() < 0 || head.getX() >= gx || head.getY() >= gy;
    }

    /** @return true if the head is inside the snake's own body */
    public boolean hitSelf() {
        return body.contains(head);
    }

    public ArrayList<Point> getBody() {
        return new ArrayList<>(body);
    }

    public Point getHead() {
        return new Point(head);
    }

    public boolean getDead() {
        return dead;
    }

    /** @return true if the snake died by hitting an obstacle (used for the crash sound) */
    public boolean hitObstacle() {
        return hitObstacle;
    }

    /** Lets the snake pass through the edges for now (blue coin power-up). */
    public void ignoreBorders(boolean ign) {
        ignoreBorders = ign;
    }

    public ImageView getImageViewHead() {
        return imageHead;
    }

    public ImageView getImageViewBody() {
        return imageBody;
    }

    public ImageView getImageViewTurn() {
        return imageTurn;
    }

    /** @return the angle the head is facing, used to rotate its sprite */
    public int getSnakeDir() {
        return snakeDir;
    }

    public ImageView getImageViewTail() {
        return imageTail;
    }

    /** Recolours all four snake sprites with the given skin. */
    public void setSkin(Skin skin) {
        ColorAdjust effect = skin.toEffect();
        imageHead.setEffect(effect);
        imageBody.setEffect(effect);
        imageTurn.setEffect(effect);
        imageTail.setEffect(effect);
    }
}
