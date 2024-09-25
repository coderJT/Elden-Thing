package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.behaviours.FollowBehaviour;
import game.behaviours.WanderBehaviour;
import game.weapons.Sting;

public class ManFly extends Enemy {

    /**
     * Constructor for ManFly.
     */
    public ManFly(Actor target) {
        super("ManFly", '%', 50, target);
        this.behaviours.put(THIRD_PRIORITY, new WanderBehaviour());
        this.behaviours.put(SECOND_PRIORITY, new FollowBehaviour(target));
        this.setIntrinsicWeapon(new Sting());

    }

}
