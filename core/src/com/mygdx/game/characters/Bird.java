package com.mygdx.game.characters;

import com.badlogic.gdx.graphics.Texture;
import com.mygdx.game.BasicGameClass;

/** Player character, including its simple four-frame wing animation. */
public class Bird {
    private final Texture[] frames;
    public final int width = 240;
    public final int height = 180;

    private float y;
    private final float movementSpeed;
    private final float maximumJumpHeight;
    private float currentJumpHeight;
    private boolean jumping;
    private int animationFrame;
    private float animationTime;

    public Bird(float startY, float movementSpeed, float maximumJumpHeight) {
        this.y = startY;
        this.movementSpeed = movementSpeed;
        this.maximumJumpHeight = maximumJumpHeight;
        this.frames = new Texture[] {
            new Texture("bird/bird0.png"),
            new Texture("bird/bird1.png"),
            new Texture("bird/bird2.png"),
            new Texture("bird/bird1.png")
        };
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public void jump() {
        jumping = true;
    }

    public Texture getImage() {
        return frames[animationFrame];
    }

    public void updateAnimation(float delta) {
        animationTime += delta;
        if (animationTime >= 0.10f) {
            animationTime = 0f;
            animationFrame = (animationFrame + 1) % frames.length;
        }
    }

    public boolean isInField() {
        return y + height >= 0 && y <= BasicGameClass.SCR_HEIGHT;
    }

    /** Movement is scaled to a 60 FPS reference rate. */
    public void fly(float delta) {
        float step = movementSpeed * Math.min(delta, 0.05f) * 60f;
        if (jumping) {
            y += step;
            currentJumpHeight += step;
            if (currentJumpHeight >= maximumJumpHeight) {
                jumping = false;
                currentJumpHeight = 0f;
            }
        } else {
            y -= step;
        }
    }

    public void dispose() {
        for (Texture frame : frames) frame.dispose();
    }
}
