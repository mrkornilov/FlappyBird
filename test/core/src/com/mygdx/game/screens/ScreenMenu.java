
package com.mygdx.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.mygdx.game.BasicGameClass;
import com.mygdx.game.components.Background;
import com.mygdx.game.components.TextButton;

/** Start screen, using the same background and button artwork as the original game. */
public class ScreenMenu implements Screen {

    private final BasicGameClass game;
    private final Background background;
    private final BitmapFont titleFont;
    private final float titleX;
    private final float titleY;

    // Кнопки главного экрана
    private final TextButton playButton;
    private final TextButton menuButton;

    // Кнопки внутреннего меню
    private final TextButton restartButton;
    private final TextButton exitButton;


    private boolean isOptionsOpen = false;

    public ScreenMenu(BasicGameClass game) {
        this.game = game;
        background = new Background("background/restart_bg.png");

        // Главное меню
        playButton = new TextButton(100, 150, "Play");
        menuButton = new TextButton(100, 350, "Menu");

        // Внутреннее меню: кнопки расположены вертикально
        restartButton = new TextButton(250, 400, "Restart");
        exitButton = new TextButton(250, 200, "Exit");

        titleFont = new BitmapFont();
        titleFont.getData().setScale(8f);
        titleFont.setColor(Color.WHITE);

        GlyphLayout title = new GlyphLayout(titleFont, "Flappy Bird");
        titleX = (BasicGameClass.SCR_WIDTH - title.width) / 2f;
        titleY = 800;
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float delta) {

        if (Gdx.input.justTouched()) {
            Vector3 touch = game.camera.unproject(
                    new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (!isOptionsOpen) {

                if (playButton.isPressed((int) touch.x, (int) touch.y)) {
                    game.setScreen(game.screenGame);
                    return;
                }

                if (menuButton.isPressed((int) touch.x, (int) touch.y)) {
                    isOptionsOpen = true;
                    return;
                }

            } else {

                if (restartButton.isPressed((int) touch.x, (int) touch.y)) {
                    game.setScreen(game.screenGame);
                    return;
                }

                if (exitButton.isPressed((int) touch.x, (int) touch.y)) {
                    Gdx.app.exit();
                    return;
                }


            }
        }

        ScreenUtils.clear(0, 0, 1, 1);

        game.camera.update();
        game.batch.setProjectionMatrix(game.camera.combined);

        game.batch.begin();

        titleFont.draw(game.batch, "Flappy Bird", titleX, titleY);

        if (!isOptionsOpen) {
            playButton.draw(game.batch);
            menuButton.draw(game.batch);
        } else {
            restartButton.draw(game.batch);
            exitButton.draw(game.batch);
        }

        game.batch.end();
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        background.dispose();
        titleFont.dispose();

        playButton.dispose();
        menuButton.dispose();
        restartButton.dispose();
        exitButton.dispose();
    }
}
