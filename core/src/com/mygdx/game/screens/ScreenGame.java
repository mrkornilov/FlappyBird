package com.mygdx.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import com.mygdx.game.BasicGameClass;
import com.mygdx.game.characters.Bird;
import com.mygdx.game.characters.Tube;
import com.mygdx.game.components.Background;
import com.mygdx.game.components.PointCounter;

/** Main gameplay screen. */
public class ScreenGame implements Screen {
    private final BasicGameClass game;
    private final int tubeCount = 3;
    private Bird bird;
    private Tube[] tubes;
    private int gamePoints;
    private boolean gameOver;
    private PointCounter pointCounter;
    private Background background;

    public ScreenGame(BasicGameClass game) {
        this.game = game;
        bird = new Bird(BasicGameClass.SCR_HEIGHT / 2f, 5f, 200f);
        pointCounter = new PointCounter(BasicGameClass.SCR_WIDTH - 400, BasicGameClass.SCR_HEIGHT - 60);
        background = new Background("background/game_bg.png");
        createTubes();
    }

    @Override
    public void show() {
        gameOver = false;
        gamePoints = 0;
        bird.setY(BasicGameClass.SCR_HEIGHT / 2f);
        createTubes();
    }

    private void createTubes() {
        if (tubes != null) {
            for (Tube tube : tubes) tube.dispose();
        }
        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) tubes[i] = new Tube(tubeCount, i);
    }

    private void finishGame() {
        if (gameOver) return;
        gameOver = true;
        game.setScreen(game.screenRestart);
    }

    @Override
    public void render(float delta) {
        if (gameOver) return;
        float frameDelta = Math.min(delta, 0.05f);

        if (Gdx.input.justTouched()) bird.jump();
        bird.fly(frameDelta);
        bird.updateAnimation(frameDelta);

        if (!bird.isInField()) {
            finishGame();
            return;
        }

        for (Tube tube : tubes) {
            tube.move(frameDelta);
            if (tube.isHit(bird)) {
                finishGame();
                return;
            }
            if (tube.needAddPoint()) {
                gamePoints++;
                tube.setPointReceived();
            }
        }

        background.move(frameDelta);
        game.camera.update();
        game.batch.setProjectionMatrix(game.camera.combined);
        game.batch.begin();
        background.draw(game.batch);
        bird.updateAnimation(0f);
        game.batch.draw(bird.getImage(), 0, bird.getY(), bird.width, bird.height);
        for (Tube tube : tubes) tube.draw(game.batch);
        pointCounter.draw(game.batch, gamePoints);
        game.batch.end();
    }

    public int getGamePoints() {
        return gamePoints;
    }

    @Override public void resize(int width, int height) { }
    @Override public void pause() { }
    @Override public void resume() { }
    @Override public void hide() { }

    @Override
    public void dispose() {
        if (bird != null) bird.dispose();
        if (tubes != null) for (Tube tube : tubes) tube.dispose();
        if (pointCounter != null) pointCounter.dispose();
        if (background != null) background.dispose();
    }
}
