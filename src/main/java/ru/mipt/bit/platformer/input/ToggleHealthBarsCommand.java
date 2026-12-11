package ru.mipt.bit.platformer.input;

/**
 * Application. Use-case: show/hide HP bars.
 */
public class ToggleHealthBarsCommand implements Command {

    private HealthBarsVisibility toggle;

    public ToggleHealthBarsCommand(HealthBarsVisibility toggle) {
        this.toggle = toggle;
    }

    @Override
    public void execute() {
        toggle.toggle();
    }
}
