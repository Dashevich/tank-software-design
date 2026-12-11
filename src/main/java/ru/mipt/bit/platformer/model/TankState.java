package ru.mipt.bit.platformer.model;

/**
 * Domain. Tank state (State pattern).
 */
public interface TankState {

    float movementDurationFactor();

    boolean canShoot();

    /**
     * How long reload takes vs the tank base cooldown.
     * 1 = normal, 0.5 = twice as often.
     */
    float shootCooldownFactor();
}
