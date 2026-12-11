package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;

import java.util.List;

/**
 * Domain. Entity: tank.
 */
public class Tank implements LevelEntity, Movable, Controllable, Obstacle, Shootable, HasHealth, CollidesWithBullet {

    private static final float FINISHED_MOVEMENT_PROGRESS = 1f;
    private static final float FLOAT_EQUALITY_THRESHOLD = 0.000001f;
    private static final float DEFAULT_SHOOT_COOLDOWN = 0.5f;

    private GridPoint2 coordinates;
    private GridPoint2 destinationCoordinates;
    private float movementProgress = FINISHED_MOVEMENT_PROGRESS;
    private Direction orientation;
    private float movementSpeed;
    private int maxHealth;
    private int health;
    private int bulletDamage;
    private float bulletSpeed;
    private float shootCooldown;
    private float remainingShootCooldown;
    private TankState state;

    public Tank(
            GridPoint2 startCoordinates,
            float movementSpeed,
            int health,
            int bulletDamage,
            float bulletSpeed
    ) {
        this(startCoordinates, movementSpeed, health, bulletDamage, bulletSpeed, DEFAULT_SHOOT_COOLDOWN);
    }

    public Tank(
            GridPoint2 startCoordinates,
            float movementSpeed,
            int health,
            int bulletDamage,
            float bulletSpeed,
            float shootCooldown
    ) {
        destinationCoordinates = new GridPoint2(startCoordinates);
        coordinates = new GridPoint2(destinationCoordinates);
        orientation = Direction.RIGHT;
        this.movementSpeed = movementSpeed;
        this.maxHealth = health;
        this.health = health;
        this.bulletDamage = bulletDamage;
        this.bulletSpeed = bulletSpeed;
        this.shootCooldown = shootCooldown;
        this.remainingShootCooldown = 0f;
        this.state = HealthBasedTankStateSelector.select(1f);
    }

    @Override
    public GridPoint2 getCoordinates() {
        return new GridPoint2(coordinates);
    }

    @Override
    public GridPoint2 getDestinationCoordinates() {
        return new GridPoint2(destinationCoordinates);
    }

    @Override
    public float getMovementProgress() {
        return movementProgress;
    }

    @Override
    public float getRotation() {
        return orientation.getRotation();
    }

    public Direction getOrientation() {
        return orientation;
    }

    public TankState getState() {
        return state;
    }

    public void setState(TankState state) {
        this.state = state;
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public int getMaxHealth() {
        return maxHealth;
    }

    public boolean isDestroyed() {
        return health <= 0;
    }

    public void takeDamage(int damage) {
        health -= damage;
        refreshStateFromHealth();
    }

    public boolean hasFinishedMovement() {
        return isEqual(movementProgress, FINISHED_MOVEMENT_PROGRESS);
    }

    public boolean isReadyToShoot() {
        return remainingShootCooldown <= 0f;
    }

    @Override
    public boolean occupies(GridPoint2 point) {
        if (coordinates.equals(point)) {
            return true;
        }
        return !hasFinishedMovement() && destinationCoordinates.equals(point);
    }

    @Override
    public void tryMove(Direction direction, Bounds bounds, List<Obstacle> obstacles) {
        if (isDestroyed() || !hasFinishedMovement()) {
            return;
        }
        orientation = direction;
        GridPoint2 nextCoordinates = direction.nextCoordinates(coordinates);
        if (bounds.contains(nextCoordinates) && !isOccupiedByOthers(nextCoordinates, obstacles)) {
            destinationCoordinates.set(nextCoordinates);
            movementProgress = 0f;
        }
    }

    @Override
    public void shoot(LogicalLevel level) {
        if (isDestroyed() || !level.contains(this) || !state.canShoot() || !isReadyToShoot()) {
            return;
        }
        GridPoint2 spawnPoint = orientation.nextCoordinates(coordinates);
        if (!level.getBounds().contains(spawnPoint)) {
            return;
        }
        Bullet bullet = new Bullet(level, this, spawnPoint, orientation, bulletDamage, bulletSpeed);
        level.add(bullet);
        remainingShootCooldown = shootCooldown * state.shootCooldownFactor();
    }

    @Override
    public void onHitBy(Bullet bullet, LogicalLevel level) {
        takeDamage(bullet.getDamage());
        if (isDestroyed()) {
            level.remove(this);
        }
    }

    @Override
    public void live(float deltaTime) {
        float movementDuration = movementSpeed * state.movementDurationFactor();
        movementProgress = continueProgress(movementProgress, deltaTime, movementDuration);
        if (hasFinishedMovement()) {
            coordinates.set(destinationCoordinates);
        }
        if (remainingShootCooldown > 0f) {
            remainingShootCooldown -= deltaTime;
            if (remainingShootCooldown < 0f) {
                remainingShootCooldown = 0f;
            }
        }
    }

    private void refreshStateFromHealth() {
        float ratio = maxHealth <= 0 ? 0f : (float) health / (float) maxHealth;
        state = HealthBasedTankStateSelector.select(ratio);
    }

    private boolean isOccupiedByOthers(GridPoint2 coordinates, List<Obstacle> obstacles) {
        for (Obstacle obstacle : obstacles) {
            if (obstacle == this) {
                continue;
            }
            if (obstacle.occupies(coordinates)) {
                return true;
            }
        }
        return false;
    }

    private static float continueProgress(float previousProgress, float deltaTime, float speed) {
        float nextProgress = previousProgress + deltaTime / speed;
        if (nextProgress < 0f) {
            return 0f;
        }
        if (nextProgress > FINISHED_MOVEMENT_PROGRESS) {
            return FINISHED_MOVEMENT_PROGRESS;
        }
        return nextProgress;
    }

    private static boolean isEqual(float left, float right) {
        return Math.abs(left - right) < FLOAT_EQUALITY_THRESHOLD;
    }
}
