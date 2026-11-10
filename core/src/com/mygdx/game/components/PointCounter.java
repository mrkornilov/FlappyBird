package com.mygdx.game.components;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

/** Draws the current score or the final score on a screen. */
public class PointCounter {
    private final int x;
    private final int y;
    private final BitmapFont font;
    private final String label;

    public PointCounter(int x, int y) {
        this(x, y, "Points: ");
    }

    public PointCounter(int x, int y, String label) {
        this.x = x;
        this.y = y;
        this.label = label;
        font = new BitmapFont();
        font.getData().setScale(5f);
        font.setColor(Color.WHITE);
    }

    public void draw(Batch batch, int points) {
        font.draw(batch, label + points, x, y);
    }

    public void dispose() {
        font.dispose();
    }
}
