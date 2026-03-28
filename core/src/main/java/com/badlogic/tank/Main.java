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
    private Texture bucketTexture;
    private Sprite bucketSprite;
    private float moveSpeed = 200f; // Velocidad de movimiento en unidades por segundo

    @Override
    public void create() {
        batch = new SpriteBatch();
        image = new Texture("libgdx.png");
        bucketTexture = new Texture("bucket.png");
        bucketSprite = new Sprite(bucketTexture);

        // Posición inicial del cubo (centrado horizontalmente)
        bucketSprite.setPosition((Gdx.graphics.getWidth() - bucketSprite.getWidth()) / 2, 50);

        Controllers.addListener(new ControllerAdapter() {
            @Override
            public boolean axisMoved(Controller controller, int axisIndex, float value) {
                if (axisIndex == 0 && Math.abs(value) > 0.2f) {
                    float delta = Gdx.graphics.getDeltaTime();
                    bucketSprite.translateX(value * moveSpeed * delta);
                    return true;
                }
                return false;
            }

            @Override
            public boolean povMoved(Controller controller, int povIndex, PovDirection value) {
                if (povIndex == 0) {
                    float delta = Gdx.graphics.getDeltaTime();
                    if (value == PovDirection.west) {
                        bucketSprite.translateX(-moveSpeed * delta);
                    } else if (value == PovDirection.east) {
                        bucketSprite.translateX(moveSpeed * delta);
                    }
                    return true;
                }
                return false;
            }
        });

    }

    @Override
    public void render() {
        // Limpiar pantalla usando OpenGL
        Gdx.gl.glClearColor(0.1f, 0.1f, 0.1f, 1.0f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();
        batch.draw(image, 140, 210);
        bucketSprite.draw(batch); // <-- Aquí se dibuja el cubo
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        image.dispose();
        bucketTexture.dispose();
    }

    // Método de entrada por polling (opcional, actualmente no usado)
    private void input() {
        for (Controller controller : Controllers.getControllers()) {
            PovDirection pov = controller.getPov(0);
            if (pov == PovDirection.west) {
                bucketSprite.translateX(-moveSpeed * Gdx.graphics.getDeltaTime());
            } else if (pov == PovDirection.east) {
                bucketSprite.translateX(moveSpeed * Gdx.graphics.getDeltaTime());
            }

            float axisX = controller.getAxis(0);
            if (Math.abs(axisX) > 0.2f) {
                bucketSprite.translateX(axisX * moveSpeed * Gdx.graphics.getDeltaTime());
            }
        }
    }
}
