package com.mygdx.game.components;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.mygdx.game.BasicGameClass;

/** Two repeating copies of a background texture create a scrolling backdrop. */
public class Background {
    private final Texture texture;
    private int firstX;
    private int secondX;
    private final float speed = 2f;

    public Background(String texturePath) {
        firstX = 0;
        secondX = BasicGameClass.SCR_WIDTH;
        texture = new Texture(texturePath);
    }

    public void move(float delta) {
        int offset = Math.round(speed * Math.min(delta, 0.05f) * 60f);
        firstX -= offset;
        secondX -= offset;
        if (firstX <= -BasicGameClass.SCR_WIDTH) firstX = BasicGameClass.SCR_WIDTH;
        if (secondX <= -BasicGameClass.SCR_WIDTH) secondX = BasicGameClass.SCR_WIDTH;
    }

    public void draw(Batch batch) {
        batch.draw(texture, firstX, 0, BasicGameClass.SCR_WIDTH, BasicGameClass.SCR_HEIGHT);
        batch.draw(texture, secondX, 0, BasicGameClass.SCR_WIDTH, BasicGameClass.SCR_HEIGHT);
    }

    public void dispose() {
        texture.dispose();
    }
}
