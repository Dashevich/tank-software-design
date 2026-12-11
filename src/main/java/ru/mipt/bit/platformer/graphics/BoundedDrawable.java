package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.math.Rectangle;

/**
 * Graphics contract (internal). Drawable that also has screen bounds.
 * Not an application port.
 */
public interface BoundedDrawable extends Drawable {

    Rectangle getBounds();
}
