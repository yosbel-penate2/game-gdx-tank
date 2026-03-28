package com.badlogic.tank;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.controllers.Controller;
import com.badlogic.gdx.controllers.Controllers;
import com.badlogic.gdx.controllers.ControllerAdapter;
import com.badlogic.gdx.controllers.PovDirection;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture image;
    private Texture tankTexture;
    private Sprite tankSprite;
    private float moveSpeed = 200f;

    @Override
    public void create() {
        batch = new SpriteBatch();
        image = new Texture("libgdx.png");
        tankTexture = new Texture("bucket.png");
        tankSprite = new Sprite(tankTexture);

        // Posición inicial del cubo (centrado horizontalmente)
        tankSprite.setPosition((Gdx.graphics.getWidth() - tankSprite.getWidth()) / 2, 50);

        Controllers.addListener(new ControllerAdapter() {
            @Override
            public boolean axisMoved(Controller controller, int axisIndex, float value) {
                if (axisIndex == 0 && Math.abs(value) > 0.2f) {
                    float delta = Gdx.graphics.getDeltaTime();
                    tankSprite.translateX(value * moveSpeed * delta);
                    return true;
                }
                return false;
            }

            @Override
            public boolean povMoved(Controller controller, int povIndex, PovDirection value) {
                if (povIndex == 0) {
                    float delta = Gdx.graphics.getDeltaTime();
                    if (value == PovDirection.west) {
                        tankSprite.translateX(-moveSpeed * delta);
                    } else if (value == PovDirection.east) {
                        tankSprite.translateX(moveSpeed * delta);
                    }
                    return true;
                }
                return false;
            }
        });

    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0.1f, 0.1f, 0.1f, 1.0f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();
        batch.draw(image, 140, 210);
        tankSprite.draw(batch);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        image.dispose();
        tankTexture.dispose();
    }
}
