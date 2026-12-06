package com.comp2042.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.comp2042.model.CoinFactory.CoinType;

/** Tests for which coin the factory picks and builds. */
class CoinFactoryTest {

    private static final int SIZE = 10;

    @BeforeAll
    static void startJavaFX() {
        // Coins load images, so JavaFX must be running.
        JavaFXTestSupport.startJavaFX();
    }

    @Test
    void specialRollsGiveSpecialCoins() {
        assertEquals(CoinType.GOLD, CoinFactory.typeForRoll(1, true, false));
        assertEquals(CoinType.RAINBOW, CoinFactory.typeForRoll(2, true, false));
        assertEquals(CoinType.BLUE, CoinFactory.typeForRoll(3, true, false));
        assertEquals(CoinType.SILVER, CoinFactory.typeForRoll(4, true, false));
         assertEquals(CoinType.DOUBLE, CoinFactory.typeForRoll(5, true, false));
    }

    @Test
    void otherRollsGiveNormalCoins() {
        // Boundaries: 0, the first roll after the specials (6), and the highest roll (11).
        assertEquals(CoinType.NORMAL, CoinFactory.typeForRoll(0, true, false));
        assertEquals(CoinType.NORMAL, CoinFactory.typeForRoll(6,  true, false));
        assertEquals(CoinType.NORMAL, CoinFactory.typeForRoll(11, true, false));
    }

    @Test
    void noSilverWhenObstaclesExist() {
        // Silver adds obstacles, so it is replaced by a normal coin if some are already there.
        assertEquals(CoinType.NORMAL, CoinFactory.typeForRoll(4, true, true));
    }

    @Test
    void powerUpsOffAlwaysGivesNormal() {
        for (int roll = 0; roll < 12; roll++) {
            assertEquals(CoinType.NORMAL, CoinFactory.typeForRoll(roll, false, false), "roll " + roll);
        }
    }

    @Test
    void buildMakesTheRightClass() {
        Obstacle obstacle = new Obstacle(SIZE, SIZE);
        Snake snake = new Snake(SIZE, SIZE, false, obstacle);
        assertTrue(CoinFactory.build(CoinType.GOLD, SIZE, SIZE, snake, obstacle) instanceof GoldCoin);
        assertTrue(CoinFactory.build(CoinType.RAINBOW, SIZE, SIZE, snake, obstacle) instanceof RainbowCoin);
        assertTrue(CoinFactory.build(CoinType.BLUE, SIZE, SIZE, snake, obstacle) instanceof BlueCoin);
        assertTrue(CoinFactory.build(CoinType.SILVER, SIZE, SIZE, snake, obstacle) instanceof SilverCoin);
                assertTrue(CoinFactory.build(CoinType.DOUBLE, SIZE, SIZE, snake, obstacle) instanceof DoubleCoin);
        assertEquals(Coin.class, CoinFactory.build(CoinType.NORMAL, SIZE, SIZE, snake, obstacle).getClass());
    }
}
