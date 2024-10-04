package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import game.behaviours.FollowBehaviour;
import game.behaviours.WanderBehaviour;
import game.weapons.Sting;

/**
 * Class representing the ManFly.
 *
 * @author Tan Wei Liang
 */
public class ManFly extends Enemy {

    /**
     * Constructor for ManFly.
     *
     * @param target the actor that the ManFly will sting or follow
     */
    public ManFly(Actor target) {
        super("ManFly", '%', 50, target);
        this.behaviours.put(THIRD_PRIORITY, new WanderBehaviour());
        this.behaviours.put(SECOND_PRIORITY, new FollowBehaviour(target));
        this.setIntrinsicWeapon(new Sting());

    }

}
