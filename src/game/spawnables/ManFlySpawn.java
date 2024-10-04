package game.spawnables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.ManFly;

/**
 * A class that represents a spawner for ManFly.
 * @author Tan Wei Liang
 */
public class ManFlySpawn extends Spawner {

    /**
     * The chance of spawning a ManFly
     */
    private int SPAWN_MANFLY_CHANCE = 15;

    /**
     * Constructor for ManFlySpawn.
     * @param map the game map
     */
    public ManFlySpawn(GameMap map, Actor target) {
        super(map);
        this.target = target;
    }

    /**
     * Spawn a ManFly at the location.
     * @param location the location to spawn the ManFly
     */
    public void spawn(Location location) {
        if (rand.nextInt(HUNDRED_PERCENT) < SPAWN_MANFLY_CHANCE && !location.containsAnActor()){
            location.addActor(new ManFly(target));
        }
    }
}
