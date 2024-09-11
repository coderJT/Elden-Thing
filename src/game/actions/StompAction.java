package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Random;

/**
 * A class that represents the Stomp action.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-09-01
 */
public class StompAction extends Action {

    /**
     * The target of the stomp action
     */
    private final Actor target;

    /**
     * The chance to hit the target
     */
    private final int CHANCE_TO_HIT = 5;

    /**
     * The damage of the stomp action
     */
    private final int DAMAGE = 100;

    /**
     * Attribute representing 100 percent
     */
    private final int HUNDRED_PERCENT = 100;

    /**
     * The chance of explosion when the stomp action is executed
     */
    private final int CHANCE_OF_EXPLOSION = 10;

    /**
     * Constructor.
     * @param target The target of the stomp action
     */
    public StompAction(Actor target) {
        this.target = target;
    }

    /**
     * Execute the stomp action by stomping the target.
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a description of the action that was performed
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        Random random = new Random();
        String result = "";

        if (random.nextInt(HUNDRED_PERCENT) < CHANCE_TO_HIT) { // 5% chance to hit
            target.hurt(DAMAGE);
            result = menuDescription(actor);
            if (!target.isConscious()) {
                result += "\n" + target.unconscious(actor, map) + "\n";
            }
        } else {
            result += actor + " misses the stomp on " + target + ".";
        }
        //return actor + " misses the stomp on " + target + ".";
        if (random.nextInt(HUNDRED_PERCENT) < CHANCE_OF_EXPLOSION) {
            ExplosionAction explosion = new ExplosionAction(actor);
            result += "\n" + explosion.execute(actor, map);
        }

        return result;
    }

    /**
     * Get the description of the stomp action.
     * @param actor The actor performing the action.
     * @return a description of the stomp action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " stomps " + target;
    }

}


