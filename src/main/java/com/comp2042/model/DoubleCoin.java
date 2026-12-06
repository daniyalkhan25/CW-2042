package com.comp2042.model;

import javafx.scene.image.Image;

/** A purple coin that turns on double points for a while when eaten. */
public class DoubleCoin extends Coin {
    private Image image = new Image("resources/views/res/doublecoin.png");

    public DoubleCoin(int x, int y, Snake snek, Obstacle obstacle) {
        super(x, y, snek, obstacle);
    }

    @Override
    public Image getImage() {
        return image;
    }
}