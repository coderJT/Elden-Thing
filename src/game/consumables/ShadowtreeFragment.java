package game.consumables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import game.actions.ConsumeAction;
import game.utils.PlayerAttributes;

/**
 * A class that represents a Shadowtree Fragment item that can be consumed by an actor.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-08-28
 */
public class ShadowtreeFragment extends Item implements Consumable {

    /**
     * The increment of maximum hit points when the actor consumes the Shadowtree Fragment
     */
    private final int HIT_POINTS_INCREMENT = 50;

    /**
     * The increment of maximum mana when the actor consumes the Shadowtree Fragment
     */
    private final int MANA_INCREMENT = 25;

    /**
     * The increment of maximum strength when the actor consumes the Shadowtree Fragment
     */
    private final int STRENGTH_INCREMENT = 5;

    /**
     * Constructor.
     */
    public ShadowtreeFragment() {
        super("Shadowtree Fragment", 'e', true);
    }

    /**
     * Consume the Shadowtree Fragment by the actor.
     * @param actor the actor that consumes the Shadowtree Fragment
     */
    @Override
    public void consume(Actor actor) {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HIT_POINTS_INCREMENT);
        actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MANA_INCREMENT);
        actor.modifyAttributeMaximum(PlayerAttributes.STRENGTH, ActorAttributeOperations.INCREASE, STRENGTH_INCREMENT);
        actor.removeItemFromInventory(this);
        System.out.println("Shadowtree Fragment is consumed by " + actor + ". " + actor + " feels stronger.");
    }

    /**
     * Get the allowable actions that the actor can perform on the Shadowtree Fragment.
     * @param actor the actor that is performing the action
     * @return the allowable actions that the actor can perform on the Shadowtree Fragment
     */
    @Override
    public ActionList allowableActions(Actor actor) {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return actions;
    }

}
