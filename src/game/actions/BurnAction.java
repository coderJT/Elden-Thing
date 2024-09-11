package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A class that represents the burn action.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-09-02
 */
public class BurnAction extends Action {

    /**
     * The Actor that is to be burned
     */
    private final Actor target;

    /**
     * The damage dealt by the burn
     */
    private final int BURN_DAMAGE = 5;

    /**
     * Constructor.
     *
     * @param target the Actor to burn
     */
    public BurnAction(Actor target) {
        this.target = target;
    }

    /**
     * Execute the burn action.
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a description of the action after it is processed
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String result = "";

        target.hurt(BURN_DAMAGE);
        if (!target.isConscious())
        {
            result += "\n" + target.unconscious(actor, map);
        }

        return result;
    }

    /**
     * Returns a description of the burn action.
     * @param actor The actor performing the action.
     * @return a string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return "The fire by explosion by " + actor + " burns " + target + ".";
    }

}
