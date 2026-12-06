package com.comp2042.model;

import java.awt.Point;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javafx.scene.paint.Color;

/**
 * One level of the game: its walls, speed, coin target and colour theme.
 * Levels are defined as data in createLevels, so adding a level needs no new game logic.
 */
public class Level {

    /** How walls are drawn: bevelled blocks (bushes, rocks, ice) or water. */
    public enum WallStyle { BLOCK, WATER }

    /**
     * The colours of a level.
     * background and backgroundAlt make the checkerboard; wallLight and wallDark give walls a bevelled edge.
     */
    public record Theme(Color background, Color backgroundAlt, Color wall, Color wallLight, Color wallDark, WallStyle style) { }

    private final String name;
    private final int target;
    private final double speedBonus;
    private final List<Point> walls;
    private final Theme theme;

    public Level(String name, int target, double speedBonus, List<Point> walls, Theme theme) {
        this.name = name;
        this.target = target;
        this.speedBonus = speedBonus;
        this.walls = walls;
        this.theme = theme;
    }

    public String getName() {
        return name;
    }

    /** @return the number of coins needed to finish this level */
    public int getTarget() {
        return target;
    }

    public double getSpeedBonus() {
        return speedBonus;
    }

    /** @return a copy of the wall squares, so callers cannot change the level */
    public List<Point> getWalls() {
        return new ArrayList<>(walls);
    }

    public Theme getTheme() {
        return theme;
    }

    /**
     * Builds the levels for a board of the given size.
     * Wall positions come from the board size, so they stay on the board if the size changes.
     */
    public static List<Level> createLevels(int width, int height) {
        int left = width / 5;
        int right = width - 1 - width / 5;
        int top = height / 5;
        int bottom = height - 1 - height / 5;
        int midX = width / 2;
        int midY = height / 2;

        List<Level> levels = new ArrayList<>();

        // Meadow: open field with a bush in each corner.
        Set<Point> meadow = new LinkedHashSet<>();
        meadow.addAll(block(2, 2, 2));
        meadow.addAll(block(width - 4, 2, 2));
        meadow.addAll(block(2, height - 4, 2));
        meadow.addAll(block(width - 4, height - 4, 2));
        levels.add(new Level("Meadow", 8, 0, new ArrayList<>(meadow), new Theme(
                Color.web("1c2b2f"), Color.web("203136"),
                Color.web("4f8f3a"), Color.web("7fc45c"), Color.web("2c5520"), WallStyle.BLOCK)));

        // Beach: a sea along the bottom with a wavy shoreline, plus two tide pools.
        Set<Point> beach = new LinkedHashSet<>();
        for (int x = 0; x < width; x++) {
            int shore = height - 3 - (x / 3) % 2;
            for (int y = shore; y < height; y++) {
                beach.add(new Point(x, y));
            }
        }
        beach.addAll(block(left, height / 4, 2));
        beach.addAll(block(right - 1, midY - 3, 2));
        levels.add(new Level("Beach", 10, 1.5, new ArrayList<>(beach), new Theme(
                Color.web("2a3442"), Color.web("2e3948"),
                Color.web("2f8fd0"), Color.web("9fdcff"), Color.web("1c5f94"), WallStyle.WATER)));

        // Desert: six rock pillars to weave between.
        Set<Point> desert = new LinkedHashSet<>();
        for (int x : new int[] {left, midX - 1, right - 1}) {
            desert.addAll(block(x, top, 2));
            desert.addAll(block(x, bottom - 1, 2));
        }
        levels.add(new Level("Desert", 12, 3, new ArrayList<>(desert), new Theme(
                Color.web("3a2c24"), Color.web("403128"),
                Color.web("b07a45"), Color.web("e0a868"), Color.web("6b4422"), WallStyle.BLOCK)));

        // Ice: a walled frame with a gap in the middle of each side.
        Set<Point> ice = new LinkedHashSet<>();
        for (int x = left; x <= right; x++) {
            if (x < midX - 2 || x > midX + 1) {
                ice.add(new Point(x, top));
                ice.add(new Point(x, bottom));
            }
        }
        for (int y = top; y <= bottom; y++) {
            if (y < midY - 2 || y > midY + 1) {
                ice.add(new Point(left, y));
                ice.add(new Point(right, y));
            }
        }
        levels.add(new Level("Ice", 15, 4.5, new ArrayList<>(ice), new Theme(
                Color.web("1e1a33"), Color.web("231e3b"),
                Color.web("7fe0e6"), Color.web("dcfbff"), Color.web("3f9aa6"), WallStyle.BLOCK)));

        return levels;
    }

    /** @return the squares of a size x size block whose top-left corner is (x, y) */
    private static List<Point> block(int x, int y, int size) {
        List<Point> squares = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                squares.add(new Point(x + i, y + j));
            }
        }
        return squares;
    }
}