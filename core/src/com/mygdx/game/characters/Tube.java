package com.mygdx.game.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.mygdx.game.BasicGameClass;
import java.util.Random;

/** A pair of pipes with a randomly positioned opening. */
public class Tube {
    private final Texture upperTube;
    private final Texture lowerTube;
    private final Random random = new Random();

    private static final int WIDTH = 200;
    private static final int HEIGHT = 700;
    private static final int GAP_HEIGHT = 400;
    private static final int EDGE_PADDING = 100;
    private static final float SPEED = 10f;

    private final int distanceBetweenTubes;
    private int x;
    private int gapCenterY;
    private boolean pointAwarded;

    public Tube(int tubeCount, int tubeIndex) {
        distanceBetweenTubes = (BasicGameClass.SCR_WIDTH + WIDTH) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIndex + BasicGameClass.SCR_WIDTH;
        upperTube = new Texture("tube/tube_flipped.png");
        lowerTube = new Texture("tube/tube.png");
        randomizeGap();
    }

    private void randomizeGap() {
        int range = BasicGameClass.SCR_HEIGHT - 2 * (EDGE_PADDING + GAP_HEIGHT / 2);
        gapCenterY = GAP_HEIGHT / 2 + EDGE_PADDING + random.nextInt(Math.max(1, range));
    }

    public boolean isHit(Bird bird) {
        boolean overlapsHorizontally = x < bird.width && x + WIDTH > 0;
        if (!overlapsHorizontally) return false;
        float birdBottom = bird.getY();
        float birdTop = birdBottom + bird.height;
        return birdBottom < gapCenterY - GAP_HEIGHT / 2f
                || birdTop > gapCenterY + GAP_HEIGHT / 2f;
    }

    public void move(float delta) {
        x -= Math.round(SPEED * Math.min(delta, 0.05f) * 60f);
        if (x < -WIDTH) {
            x = BasicGameClass.SCR_WIDTH + distanceBetweenTubes;
            pointAwarded = false;
            randomizeGap();
        }
    }

    public void draw(Batch batch) {
        batch.draw(upperTube, x, gapCenterY + GAP_HEIGHT / 2f, WIDTH, HEIGHT);
        batch.draw(lowerTube, x, gapCenterY - GAP_HEIGHT / 2f - HEIGHT, WIDTH, HEIGHT);
    }

    public boolean needAddPoint() {
        return x + WIDTH < 0 && !pointAwarded;
    }

    public void setPointReceived() {
        pointAwarded = true;
    }

    public void dispose() {
        upperTube.dispose();
        lowerTube.dispose();
    }
}
