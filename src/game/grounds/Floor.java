package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import game.utils.Ability;

/**
 * A class that represents the floor inside a building.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * Tan Wei Liang
 */
public class Floor extends Ground {

    /**
     * Constructor.
     */
    public Floor() {
        super('_', "Floor");
        this.addCapability(Ability.BURNABLE);
    }

    /**
     * Check if the Actor can enter the floor.
     * @param actor the Actor to check
     * @return true if the Actor can enter the floor, false otherwise
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return actor.hasCapability(Ability.CAN_ENTER_FLOOR);
    }
}
