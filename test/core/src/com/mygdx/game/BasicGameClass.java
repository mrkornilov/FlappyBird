package com.mygdx.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.game.screens.ScreenGame;
import com.mygdx.game.screens.ScreenMenu;
import com.mygdx.game.screens.ScreenRestart;

/** Main game object. Owns the shared renderer and all game screens. */
public class BasicGameClass extends Game {
    public static final int SCR_WIDTH = 2400;
    public static final int SCR_HEIGHT = 1080;

    public OrthographicCamera camera;
    public SpriteBatch batch;
    public ScreenMenu screenMenu;
    public ScreenGame screenGame;
    public ScreenRestart screenRestart;

    @Override
    public void create() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);
        batch = new SpriteBatch();

        screenMenu = new ScreenMenu(this);
        screenGame = new ScreenGame(this);
        screenRestart = new ScreenRestart(this);
        setScreen(screenMenu);
    }

    @Override
    public void dispose() {
        if (screenMenu != null) screenMenu.dispose();
        if (screenGame != null) screenGame.dispose();
        if (screenRestart != null) screenRestart.dispose();
        if (batch != null) batch.dispose();
    }
}
