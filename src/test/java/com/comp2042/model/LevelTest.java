package com.comp2042.model;

import java.awt.Point;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;


/** Tests that the levels are set up safely and get harder. */
class LevelTest {

    // The game's board size.
    private static final int SIZE = 20;

    @Test
    void thereAreFourLevels() {
        assertEquals(4, Level.createLevels(SIZE, SIZE).size());
    }

    @Test
    void wallsStayOnTheBoard() {
        // Check the real size and a smaller one, since positions come from the board size.
        for (int size : new int[] {SIZE, 10}) {
            for (Level level : Level.createLevels(size, size)) {
                for (Point p : level.getWalls()) {
                    assertTrue(p.x >= 0 && p.x < size && p.y >= 0 && p.y < size, level.getName() + " wall off the board: " + p);
                }
            }
        }
    }

    @Test
    void wallsKeepClearOfSnakeStart() {
        // The snake starts at the centre; a wall within 3 squares would kill it almost straight away.
        Point start = new Point(SIZE / 2, SIZE / 2);
        for (Level level : Level.createLevels(SIZE, SIZE)) {
            for (Point p : level.getWalls()) {
                assertTrue(p.distance(start) >= 3, level.getName() + " wall too close to the start: " + p);
            }
        }
    }

    @Test
    void noWallIsPlacedTwice() {
        // Duplicates would make the win target wrong, because each wall lowers it by one.
        for (Level level : Level.createLevels(SIZE, SIZE)) {
            List<Point> walls = level.getWalls();
            assertEquals(new HashSet<>(walls).size(), walls.size(), level.getName() + " has a duplicate wall");
        }
    }

    @Test
    void everyLevelHasATarget() {
        for (Level level : Level.createLevels(SIZE, SIZE)) {
            assertTrue(level.getTarget() > 0, level.getName() + " needs a coin target");
        }
    }

    @Test
    void levelsGetFaster() {
        List<Level> levels = Level.createLevels(SIZE, SIZE);
        for (int i = 1; i < levels.size(); i++) {
            assertTrue(levels.get(i).getSpeedBonus() > levels.get(i - 1).getSpeedBonus(), levels.get(i).getName() + " should be faster");
        }
    }

    @Test
    void beachUsesWater() {
        Level beach = Level.createLevels(SIZE, SIZE).get(1);
        assertEquals(Level.WallStyle.WATER, beach.getTheme().style());
    }

    @Test
    void wallsCannotBeChangedFromOutside() {
        Level desert = Level.createLevels(SIZE, SIZE).get(2);
        int before = desert.getWalls().size();
        desert.getWalls().clear();
        assertEquals(before, desert.getWalls().size());
    }

    @Test
    void decorationsAreOnTheFloor() {
        for (Level level : Level.createLevels(SIZE, SIZE)) {
            List<Point> decorations = level.getDecorations(SIZE, SIZE);
            assertFalse(decorations.isEmpty(), level.getName() + " has no decorations");
            for (Point p : decorations) {
                assertTrue(p.x >= 0 && p.x < SIZE && p.y >= 0 && p.y < SIZE, level.getName() + " decoration off the board: " + p);
                assertFalse(level.getWalls().contains(p), level.getName() + " decoration on a wall: " + p);
            }
        }
    }

    @Test
    void decorationsStayInTheSamePlace() {
        Level meadow = Level.createLevels(SIZE, SIZE).get(0);
        assertEquals(meadow.getDecorations(SIZE, SIZE), meadow.getDecorations(SIZE, SIZE));
    }
}