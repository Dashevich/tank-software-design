package ru.mipt.bit.platformer.graphics;

import ru.mipt.bit.platformer.input.HealthBarsVisibility;

/**
 * Application flag used by graphics. Implements the app port HealthBarsVisibility.
 */
public class HealthBarsToggle implements HealthBarsVisibility {

    private boolean visible;

    @Override
    public void toggle() {
        visible = !visible;
    }

    @Override
    public boolean isVisible() {
        return visible;
    }
}
