package com.comp2042.model;

import javafx.scene.effect.ColorAdjust;

/** The snake colours the player can pick on the main menu. Each one recolours the snake sprites. */
public enum Skin {
    CLASSIC("Classic", 0, 0, 0),
    GOLD("Gold", -0.40, 0.3, 0.5),
    ICE("Ice", 0.5, -0.2, 0.25),
    LAVA("Lava", -0.58, 0.2, 0),
    GHOST("Ghost", 0, -1, 0.35);

    private final String displayName;
    private final double hue;
    private final double saturation;
    private final double brightness;

    Skin(String displayName, double hue, double saturation, double brightness) {
        this.displayName = displayName;
        this.hue = hue;
        this.saturation = saturation;
        this.brightness = brightness;
    }

    /** Returns the name shown on the menu. */
    public String getDisplayName() {
        return displayName;
    }

    /** Returns a colour effect that turns the green sprites into this skin's colour. */
    public ColorAdjust toEffect() {
        return new ColorAdjust(hue, saturation, brightness, 0);
    }

    /** Returns the next skin, going back to the first after the last. */
    public Skin next() {
        Skin[] all = values();
        return all[(ordinal() + 1) % all.length];
    }

    /** Returns the previous skin, going round to the last before the first. */
    public Skin previous() {
        Skin[] all = values();
        return all[(ordinal() - 1 + all.length) % all.length];
    }
}