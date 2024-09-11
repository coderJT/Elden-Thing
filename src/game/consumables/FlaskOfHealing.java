package game.consumables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

/**
 * A class that represents Flask of Healing in the game.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-08-28
 */
public class FlaskOfHealing extends Flask {

    /**
     * The amount of health that the flask will heal
     */
    private final int HEAL_AMOUNT = 150;

    /**
     * Constructor.
     */
    public FlaskOfHealing() {
        super("Flask of Healing", 'u', 5);
    }

    /**
     * Consume the flask by the actor
     * @param actor the actor that consumes the flask
     */
    @Override
    public void consume(Actor actor) {
        if (getCharges() > NO_CHARGES_LEFT){
            actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEAL_AMOUNT);
            this.decrementCharges();
            System.out.println("Flask of Healing is consumed by " + actor + ". " + actor + " is healed.");
        }
        else{
            System.out.println("Flask of Healing is empty.");
        }

    }

}
