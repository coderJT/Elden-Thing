package game.consumables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

/**
 * A class that represents Flask of Rejuvenation in the game.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-08-28
 */
public class FlaskOfRejuvenation extends Flask {

    /**
     * The amount of mana that the flask will restore
     */
    private final int RESTORE_MANA_AMOUNT = 100;

    /**
     * Constructor.
     */
    public FlaskOfRejuvenation(){
        super("Flask of Rejuvenation", 'o', 3);
    }

    /**
     * Consume the flask by the actor
     * @param actor the actor that consumes the flask
     */
    @Override
    public void consume(Actor actor){
        if (getCharges() > NO_CHARGES_LEFT){
            actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, RESTORE_MANA_AMOUNT);
            this.decrementCharges();
            System.out.println("Flask of Rejuvenation is consumed by " + actor + ". " + actor + " feels rejuvenated.");
        }
        else{
            System.out.println("Flask of Rejuvenation is empty.");
        }
    }
}
