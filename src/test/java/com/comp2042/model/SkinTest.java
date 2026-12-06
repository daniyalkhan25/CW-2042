package com.comp2042.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import javafx.scene.effect.ColorAdjust;

/** Tests for cycling through skins and their colour effects. */
class SkinTest {

    @BeforeAll
    static void startJavaFX() {
        JavaFXTestSupport.startJavaFX();
    }

    @Test
    void classicLeavesColoursUnchanged() {
        ColorAdjust effect = Skin.CLASSIC.toEffect();
        assertEquals(0, effect.getHue());
        assertEquals(0, effect.getSaturation());
        assertEquals(0, effect.getBrightness());
    }

    @Test
    void nextWrapsFromLastToFirst() {
        assertEquals(Skin.GOLD, Skin.CLASSIC.next());
        assertEquals(Skin.CLASSIC, Skin.GHOST.next());
    }

    @Test
    void previousWrapsFromFirstToLast() {
        assertEquals(Skin.GHOST, Skin.CLASSIC.previous());
    }

    @Test
    void nextThenPreviousGetsBackToTheSameSkin() {
        for (Skin skin : Skin.values()) {
            assertEquals(skin, skin.next().previous());
        }
    }

    @Test
    void everySkinHasAName() {
        for (Skin skin : Skin.values()) {
            assertFalse(skin.getDisplayName().isBlank());
        }
    }

    @Test
    void snakeUsesTheSkinColours() {
        Snake snake = new Snake(10, 10, false, new Obstacle(10, 10));
        snake.setSkin(Skin.LAVA);
        ColorAdjust effect = (ColorAdjust) snake.getImageViewHead().getEffect();
        assertEquals(Skin.LAVA.toEffect().getHue(), effect.getHue());
    }

    @Test
    void gameStartsWithClassicSkin() {
        assertEquals(Skin.CLASSIC, new Game(20, 20, true, 'N').getSkin());
    }
}