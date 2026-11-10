package com.mygdx.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.mygdx.game.BasicGameClass;
import com.mygdx.game.components.Background;
import com.mygdx.game.components.PointCounter;
import com.mygdx.game.components.TextButton;

/** Game-over screen with the final score and navigation controls. */
public class ScreenRestart implements Screen {
    private final BasicGameClass game;
    private final Background background;
    private final TextButton restartButton;
    private final TextButton menuButton;
    private final PointCounter finalScore;
    private final BitmapFont headingFont;

    public ScreenRestart(BasicGameClass game) {
        this.game = game;
        background = new Background("background/restart_bg.png");
        restartButton = new TextButton(100, 430, "Restart");
        menuButton = new TextButton(650, 430, "Menu");
        finalScore = new PointCounter(100, 700, "Score: ");
        headingFont = new BitmapFont();
        headingFont.getData().setScale(7f);
        headingFont.setColor(Color.WHITE);
    }

    @Override public void show() { }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            Vector3 touch = game.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
            int x = (int) touch.x;
            int y = (int) touch.y;
            if (restartButton.isPressed(x, y)) {
                game.setScreen(game.screenGame);
                return;
            }
            if (menuButton.isPressed(x, y)) {
                game.setScreen(game.screenMenu);
                return;
            }
        }

        ScreenUtils.clear(0, 0, 1, 1);
        game.camera.update();
        game.batch.setProjectionMatrix(game.camera.combined);
        game.batch.begin();
        background.draw(game.batch);
        headingFont.draw(game.batch, "Game Over", 100, 900);
        finalScore.draw(game.batch, game.screenGame.getGamePoints());
        restartButton.draw(game.batch);
        menuButton.draw(game.batch);
        game.batch.end();
    }

    @Override public void resize(int width, int height) { }
    @Override public void pause() { }
    @Override public void resume() { }
    @Override public void hide() { }

    @Override
    public void dispose() {
        background.dispose();
        restartButton.dispose();
        menuButton.dispose();
        finalScore.dispose();
        headingFont.dispose();
    }
}
