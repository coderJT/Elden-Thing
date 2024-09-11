package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.consumables.Consumable;

/**
 * Class representing an action of consuming.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-08-30
 */
public class ConsumeAction extends Action {

    /**
     * The consumable to be consumed
     */
    private Consumable consumable;

    /**
     * Constructor.
     *
     * @param consumable the consumable to be consumed
     */
    public ConsumeAction(Consumable consumable) {
        this.consumable = consumable;
    }

    /**
     * Execute the consume action.
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a description of the action after it is processed
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        consumable.consume(actor);

        String result = "";
        if (!actor.isConscious()){
            result += actor.unconscious(actor, map) + "\n";
        }
        return result;
    }

    /**
     * Returns a description of the consume action.
     * @param actor The actor performing the action.
     * @return a string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " consumes " + consumable;
    }

}
