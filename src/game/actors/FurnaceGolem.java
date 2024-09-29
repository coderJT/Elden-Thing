package game.actors;


import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import game.behaviours.FollowBehaviour;
import game.behaviours.WanderBehaviour;
import game.weapons.Stomp;

import java.util.Map;
import java.util.TreeMap;

/**
 * Class representing the Furnace Golem
 *
 * @author Adrian Kristanto
 * Modified by:
 * @author Tan Wei Liang
 */
public class FurnaceGolem extends Enemy {

    /**
     * A map of behaviours that the Furnace Golem can do
     */
    private Map<Integer, Behaviour> behaviours = new TreeMap<>();


    /**
     * Constructor.
     *
     * @param actor the actor that the Furnace Golem will stomp or follow
     */
    public FurnaceGolem(Actor actor) {
        super("Furnace Golem", 'A', 1000, actor);
        this.behaviours.put(THIRD_PRIORITY, new WanderBehaviour());
        this.behaviours.put(SECOND_PRIORITY, new FollowBehaviour(actor));
        this.setIntrinsicWeapon(new Stomp());
    }

}