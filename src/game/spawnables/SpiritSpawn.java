package game.spawnables;


import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Spirit;

public class SpiritSpawn extends Spawner {

    /**
     * The chance of spawning a Spirit
     */
    private int SPAWN_SPIRIT_CHANCE = 20;


    /**
     * Constructor for SpiritSpawn.
     * @param map the game map
     */
    public SpiritSpawn(GameMap map, Actor target) {
        super(map);
        this.target = target;
    }


    /**
     * Spawn a Spirit at the location.
     * @param location the location to spawn the Spirit
     */
    public void spawn(Location location) {

        if (rand.nextInt(HUNDRED_PERCENT) < SPAWN_SPIRIT_CHANCE && !location.containsAnActor()) {
            location.addActor(new Spirit(target));
        }
    }
}
