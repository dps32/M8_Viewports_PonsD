package io.github.viewports;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;


public class Main extends ApplicationAdapter {
    
    private SpriteBatch batch;
    public FitViewport viewport;
    
    Texture ballTexture;
    float posx, posy, velx, vely;
    float ballSize;
    
    @Override
    public void create() {
        batch = new SpriteBatch();
        viewport = new FitViewport(8, 5);
        
        // crear texture de la pelota con pixmap
        Pixmap ballPixmap = new Pixmap(100, 100, Pixmap.Format.RGBA8888);
        ballPixmap.setColor(Color.RED);
        ballPixmap.fillCircle(50, 50, 50);
        ballTexture = new Texture(ballPixmap);
        ballPixmap.dispose();
        
        posx = 4f;
        posy = 2.5f;
        velx = 2f;
        vely = 1.5f;
        ballSize = 1f;
    }
    
    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();
        
        // calcular posicion por el movimiento
        posx = posx + velx * delta;
        posy = posy + vely * delta;
        
        // rebotes en los limites
        if (posx < 0 || posx > viewport.getWorldWidth() - ballSize) {
            velx = velx * -1;
            if (posx < 0) posx = 0;
            if (posx > viewport.getWorldWidth() - ballSize) posx = viewport.getWorldWidth() - ballSize;
        }
        
        if (posy < 0 || posy > viewport.getWorldHeight() - ballSize) {
            vely = vely * -1;
            if (posy < 0) posy = 0;
            if (posy > viewport.getWorldHeight() - ballSize) posy = viewport.getWorldHeight() - ballSize;
        }
        
        // pintar
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        
        batch.begin();
        batch.draw(ballTexture, posx, posy, ballSize, ballSize);
        batch.end();
    }
    
    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }
    
    @Override
    public void dispose() {
        batch.dispose();
        ballTexture.dispose();
    }
}
