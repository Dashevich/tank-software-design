package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.model.HasHealth;

/**
 * Graphics contract (internal). How an HP bar is drawn with LibGDX.
 * Not an application port.
 */
public interface HealthBarDrawer {

    void draw(Batch batch, Rectangle bounds, HasHealth hasHealth);

    void dispose();
}
