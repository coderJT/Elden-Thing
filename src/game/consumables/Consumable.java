package game.consumables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;

/**
 * Interface for consumable
 * Consumables are things that can be consumed by actors
 * Consuming a consumable will have an effect on the actor
 * Consumables must implement the consume method
 * Consumables must implement the allowableActions method
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-08-29
 */
public interface Consumable {

    /**
     * Consumes the consumable
     * @param actor the actor that consumes the consumable
     */
    void consume(Actor actor);

    /**
     * Returns the ActionList of actions that can be performed on the consumable
     * @param actor the actor that is performing the action
     * @return the ActionList of actions that can be performed on the consumable
     */
    ActionList allowableActions(Actor actor);
}
