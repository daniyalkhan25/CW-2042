package com.comp2042.model;

import java.util.List;

import javafx.scene.paint.Color;

/**
 * Holds the state of one game: board size, difficulty, score, current level
 * and the active bonuses (double points and combo).
 */
public class Game {
    private int width;
    private int height;
    private int score;
    private int maxScore;
    private double multiplier;
    private int scorePoints;
    private double speed;
    private boolean powerUp;
    private boolean noBorder;
    private final List<Level> levels;
    private int levelIndex = 0;
    private final DoublePoints doublePoints = new DoublePoints();
    private final Combo combo = new Combo();
    private Skin skin = Skin.CLASSIC;

    /**
     * Creates a game and builds its levels.
     *
     * @param x          board width in cells
     * @param y          board height in cells
     * @param powerUp    true if special coins can appear
     * @param difficulty 'E', 'N' or 'H'; anything else falls back to normal
     */
    public Game(int x, int y, boolean powerUp, char difficulty) {
        if (difficulty == 'E') {
            speed = 6.5;
            noBorder = true;
        } else if (difficulty == 'N') {
            speed = 7.5;
            noBorder = false;
        } else if (difficulty == 'H') {
            speed = 11;
            noBorder = false;
        } else {
            speed = 7.5;
            noBorder = false;
        }

        this.powerUp = powerUp;
        width = x;
        height = y;
        maxScore = x * y - 2;
        if (height > 50) {
            multiplier = 10;
        } else {
            multiplier = 20;
        }
        levels = Level.createLevels(x, y);
    }

    /** @return true if the board is full or the last level's target is reached */
    public boolean gameWon() {
        return score == maxScore || (levelComplete() && !hasNextLevel());
    }

    public void incScore() {
        score++;
    }

    /** Lowers the highest possible score when walls or obstacles block cells. */
    public void decMaxScore(int num) {
        this.maxScore -= num;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    /** Restarts the game from level 1 with no score and no bonuses. */
    public void resetScore() {
        score = 0;
        scorePoints = 0;
        maxScore = width * height - 2;
        levelIndex = 0;
        doublePoints.reset();
        combo.reset();
    }

    public Color getColor() {
        return getLevel().getTheme().background();
    }

    /** @return the size of one cell in pixels */
    public double getMultiplier() {
        return multiplier;
    }

     /**
     * Adds a coin's points, multiplied by double points and the combo (up to x8).
     *
     * @param n the coin's base points
     */
    public void addPoints(int n) {
        scorePoints += n * doublePoints.getMultiplier() * combo.getMultiplier();
    }

    public int getScorePoints() {
        return scorePoints;
    }

    public boolean isPowerUp() {
        return powerUp;
    }

    /** @return moves per second: difficulty speed plus the level's bonus */
    public double getSpeed() {
        return speed + getLevel().getSpeedBonus();
    }

    /** @return true if the snake wraps around the edges (easy mode) */
    public boolean isNoBorder() {
        return noBorder;
    }
    public Level getLevel() {
        return levels.get(levelIndex);
    }
    public int getLevelNumber() {
        return levelIndex + 1;
    }
    public boolean hasNextLevel() {
        return levelIndex < levels.size() - 1;
    }
    public boolean levelComplete() {
        return score >= getLevel().getTarget();
    }

    /** Moves to the next level; points are kept, coin count and bonuses reset. */
    public void nextLevel() {
        levelIndex++;
        score = 0;
        maxScore = width * height - 2;
        doublePoints.reset();
        combo.reset();
    }

    public DoublePoints getDoublePoints() {
        return doublePoints;
    }
    public Combo getCombo() {
        return combo;
    }

    public Skin getSkin() {
        return skin;
    }

    public void setSkin(Skin skin) {
        this.skin = skin;
    }
}
