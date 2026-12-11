package ru.mipt.bit.platformer.input;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ToggleHealthBarsCommandTest {

    @Test
    public void executeTogglesVisibility() {
        HealthBarsVisibility toggle = new FakeHealthBarsVisibility();
        ToggleHealthBarsCommand command = new ToggleHealthBarsCommand(toggle);

        command.execute();
        assertTrue(toggle.isVisible());

        command.execute();
        assertFalse(toggle.isVisible());
    }

    private static class FakeHealthBarsVisibility implements HealthBarsVisibility {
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
}
