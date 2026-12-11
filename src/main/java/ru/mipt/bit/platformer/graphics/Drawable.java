package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.graphics.g2d.Batch;

/**
 * Graphics contract (internal). How a sprite is drawn with LibGDX.
 * Not an application port.
 */
public interface Drawable {

    void draw(Batch batch);

    void dispose();
}
