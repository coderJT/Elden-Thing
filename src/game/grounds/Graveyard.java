package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.utils.Spawnable;
import game.actors.ManFly;
import game.actors.Spirit;
import java.util.Random;

/**
 * A class that represents the Graveyard.
 *
 * @author Tan Wei Liang
 */
public class Graveyard extends Ground implements Spawnable {

    /**
     * The chance of spawning a Spirit
     */
    private int SPAWN_SPIRIT_CHANCE = 20;

    /**
     * The chance of spawning a ManFly
     */
    private int SPAWN_MANFLY_CHANCE = 15;

    /**
     * The percentage of 100
     */
    private int HUNDRED_PERCENT = 100;

    /**
     * The target of the ailment spawned by Graveyard
     */
    private Actor target;

    /**
     * Constructor for Graveyard.
     * @param target the target of the ailment spawned by Graveyard
     */
    public Graveyard(Actor target) {
        super('n', "Graveyard");
        this.target = target;
    }

    /**
     * Tick method for Graveyard.
     * @param location the location of the Graveyard
     */
    @Override
    public void tick(Location location) {
        spawn(location);
    }

    /**
     * Spawn an entity at the location.
     * @param location the location to spawn the entity
     */
    @Override
    public void spawn(Location location) {
        Random random = new Random();

        if (location.map().toString().equals("Belurat, Tower Settlement") && random.nextInt(HUNDRED_PERCENT) < SPAWN_SPIRIT_CHANCE && !location.containsAnActor()) {
            location.addActor(new Spirit(target));

            } else if (location.map().toString().equals("Belurat Sewers") && random.nextInt(HUNDRED_PERCENT) < SPAWN_MANFLY_CHANCE && !location.containsAnActor()){
            location.addActor(new ManFly(target));
        }

        }

}
