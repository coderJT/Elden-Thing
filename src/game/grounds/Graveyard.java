package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import spawnables.Spawnable;

/**
 * A class that represents the Graveyard.
 *
 * @author Tan Wei Liang
 */
public class Graveyard extends Ground {


    /**
     * The spawnable entity that will be spawned by Graveyard
     */
    private Spawnable spawnable;

    /**
     * Constructor for Graveyard.
     * @param spawnable the spawnable entity that will be spawned by Graveyard
     */
    public Graveyard(Spawnable spawnable) {
        super('n', "Graveyard");
        this.spawnable = spawnable;
    }

    /**
     * Tick method for Graveyard.
     * @param location the location of the Graveyard
     */
    @Override
    public void tick(Location location) {
        spawnable.spawn(location);
    }



}
