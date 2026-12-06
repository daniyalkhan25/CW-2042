package com.comp2042.model;

import javafx.scene.image.Image;

/** A rainbow coin that speeds the snake up until the next coin is eaten. */
public class RainbowCoin extends Coin {
    private Image image = new Image("resources/views/res/rainbowcoin.png");

    public RainbowCoin(int x, int y, Snake snek, Obstacle obstacle) {
        super(x, y, snek, obstacle);
    }

    public int getPoints() {
        int points = 5;
        return points;
    }

    /** @return how many extra moves per second the snake gets */
    public double getSpeedBonus() {
        double speedBonus = 3;
        return speedBonus;
    }

    public Image getImage() {
        return image;
    }
}
