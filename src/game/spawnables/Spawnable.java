package game.spawnables;

import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface that represents an entity that can spawn entities.
 *
 * @author Tan Wei Liang
 *
 */
public interface Spawnable {

        /**
        * Spawn an entity at the location.
        * @param location the location to spawn the entity
        */
        void spawn(Location location);
}
