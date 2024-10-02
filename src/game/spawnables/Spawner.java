package game.spawnables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.Random;

/**
 * An abstract class that represents a spawner.
 *
 * @author Tan Wei Liang
 */
public abstract class Spawner implements Spawnable {

    /**
     * The game map where the spawner is located
     */
    protected GameMap map;

    Random rand = new Random();

    /**
     * The percentage of 100
     */
    protected int HUNDRED_PERCENT = 100;

    /**
     * The target of the spawner
     */
    protected Actor target;

    /**
     * Constructor for Spawner.
     * @param map the game map
     */
    public Spawner(GameMap map) {
        this.map = map;
    }

    /**
     * Spawn an entity at the location.
     * @param location the location to spawn the entity
     */
    @Override
    public abstract void spawn(Location location);

}
