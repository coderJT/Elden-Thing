package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import game.behaviours.WanderBehaviour;
import game.weapons.BareFist;

/**
 * Class representing the Spirit.
 *
 * @author Tan Wei Liang
 */
public class Spirit extends Enemy {

    /**
     * Constructor for Spirit.
     * @param target the actor that the Spirit will attack
     */
    public Spirit(Actor target) {
        super("Spirit", '&', 100, target);
        this.behaviours.put(SECOND_PRIORITY, new WanderBehaviour());

        this.setIntrinsicWeapon(new BareFist());
    }


}
