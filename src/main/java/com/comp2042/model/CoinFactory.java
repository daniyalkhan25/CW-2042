 package com.comp2042.model;

import java.util.Random;

public class CoinFactory {

    
    public enum CoinType { NORMAL, GOLD, RAINBOW, BLUE, SILVER, DOUBLE }

    
    private static final int ROLL_RANGE = 12;

    private final Random rnd = new Random();

    
    public Coin create(int width, int height, Snake snek, Obstacle obstacle, boolean powerUps) {
        boolean hasObstacles = !obstacle.getObstacles().isEmpty();
        CoinType type = typeForRoll(rnd.nextInt(ROLL_RANGE), powerUps, hasObstacles);
        return build(type, width, height, snek, obstacle);
    }

    
    static CoinType typeForRoll(int roll, boolean powerUps, boolean hasObstacles) {
        if (!powerUps) return CoinType.NORMAL;
        switch (roll) {
            case 1: return CoinType.GOLD;
            case 2: return CoinType.RAINBOW;
            case 3: return CoinType.BLUE;
            case 4: return hasObstacles ? CoinType.NORMAL : CoinType.SILVER;
            case 5: return CoinType.DOUBLE;
            default: return CoinType.NORMAL;
        }
    }

    static Coin build(CoinType type, int width, int height, Snake snek, Obstacle obstacle) {
        switch (type) {
            case GOLD:    return new GoldCoin(width, height, snek, obstacle);
            case RAINBOW: return new RainbowCoin(width, height, snek, obstacle);
            case BLUE:    return new BlueCoin(width, height, snek, obstacle);
            case SILVER:  return new SilverCoin(width, height, snek, obstacle);
            case DOUBLE:  return new DoubleCoin(width, height, snek, obstacle);
            default:      return new Coin(width, height, snek, obstacle);
        }
    }
}

