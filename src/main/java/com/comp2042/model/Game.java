package com.comp2042.model;

import java.util.List;

import javafx.scene.paint.Color;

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

    public boolean gameWon() {
        return score == maxScore || (levelComplete() && !hasNextLevel());
    }

    public void incScore() {
        score++;
    }

    public void decMaxScore(int num) {
        this.maxScore -= num;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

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

    public double getMultiplier() {
        return multiplier;
    }

    public void addPoints(int n) {
        scorePoints += n * doublePoints.getMultiplier() * combo.getMultiplier();
    }

    public int getScorePoints() {
        return scorePoints;
    }

    public boolean isPowerUp() {
        return powerUp;
    }

    public double getSpeed() {
        return speed + getLevel().getSpeedBonus();
    }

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
