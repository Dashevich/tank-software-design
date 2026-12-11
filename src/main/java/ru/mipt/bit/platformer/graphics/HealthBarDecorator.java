package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.graphics.g2d.Batch;
import ru.mipt.bit.platformer.input.HealthBarsVisibility;
import ru.mipt.bit.platformer.model.HasHealth;

/**
 * Adapter. Draws object, then HP on top when the visibility port says so.
 */
public class HealthBarDecorator implements Drawable {

    private Drawable delegate;
    private BoundedDrawable boundsSource;
    private HasHealth hasHealth;
    private HealthBarsVisibility visibility;
    private HealthBarDrawer healthBarDrawer;

    public HealthBarDecorator(
            Drawable delegate,
            BoundedDrawable boundsSource,
            HasHealth hasHealth,
            HealthBarsVisibility visibility
    ) {
        this(delegate, boundsSource, hasHealth, visibility, new TextureHealthBarDrawer());
    }

    public HealthBarDecorator(
            Drawable delegate,
            BoundedDrawable boundsSource,
            HasHealth hasHealth,
            HealthBarsVisibility visibility,
            HealthBarDrawer healthBarDrawer
    ) {
        this.delegate = delegate;
        this.boundsSource = boundsSource;
        this.hasHealth = hasHealth;
        this.visibility = visibility;
        this.healthBarDrawer = healthBarDrawer;
    }

    @Override
    public void draw(Batch batch) {
        delegate.draw(batch);
        if (visibility.isVisible()) {
            healthBarDrawer.draw(batch, boundsSource.getBounds(), hasHealth);
        }
    }

    @Override
    public void dispose() {
        delegate.dispose();
        healthBarDrawer.dispose();
    }
}
