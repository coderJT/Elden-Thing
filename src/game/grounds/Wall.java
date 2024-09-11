package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import game.utils.Ability;

/**
 * A class representing a wall that cannot be entered by any actor
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author Tan Wei Liang
 */
public class Wall extends Ground {

    /**
     * Constructor.
     */
    public Wall() {

        super('#', "Wall");
        this.addCapability(Ability.BURNABLE);
    }

    /**
     * Check if the actor can enter the wall
     * @param actor The actor to check
     * @return false
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
