package ru.mipt.bit.platformer.input;

/**
 * Port. Show or hide HP bars. App does not depend on graphics types here.
 */
public interface HealthBarsVisibility {

    void toggle();

    boolean isVisible();
}
