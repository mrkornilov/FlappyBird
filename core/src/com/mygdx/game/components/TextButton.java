package com.mygdx.game.components;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

/** Button rendered with the project's original button artwork. */
public class TextButton {
    private final BitmapFont font;
    private final String text;
    private final Texture texture;
    private final int x;
    private final int y;
    private final int buttonWidth;
    private final int buttonHeight;
    private final float textX;
    private final float textY;

    public TextButton(int x, int y, String text) {
        this.x = x;
        this.y = y;
        this.text = text;
        font = new BitmapFont();
        font.getData().setScale(5f);
        font.setColor(Color.WHITE);
        texture = new Texture("button/button_bg.png");
        buttonWidth = texture.getWidth();
        buttonHeight = texture.getHeight();

        GlyphLayout layout = new GlyphLayout(font, text);
        textX = x + (buttonWidth - layout.width) / 2f;
        textY = y + (buttonHeight + layout.height) / 2f;
    }

    public boolean isPressed(int touchX, int touchY) {
        return touchX >= x && touchX <= x + buttonWidth
                && touchY >= y && touchY <= y + buttonHeight;
    }

    public void draw(Batch batch) {
        batch.draw(texture, x, y, buttonWidth, buttonHeight);
        font.draw(batch, text, textX, textY);
    }

    public void dispose() {
        texture.dispose();
        font.dispose();
    }
}
