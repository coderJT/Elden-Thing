package game.consumables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.actions.ConsumeAction;

/**
 * Abstract class representing a flask item that can be consumed by an actor.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-08-28
 */
public abstract class Flask extends Item implements Consumable {

    /**
     * The number of charges of the flask
     */
    private int charges;

    /**
     * The charge indicating that the flask has no charges left
     */
    protected final int NO_CHARGES_LEFT = 0;

    /**
     * Constructor.
     * @param name The name of the flask
     * @param displayChar The character to display the flask
     * @param charges The number of charges of the flask
     */
    public Flask(String name, char displayChar, int charges) {
        super(name, displayChar, true);
        this.charges = charges;
    }

    /**
     * Get the number of charges of the flask
     * @return the number of charges of the flask
     */
    public int getCharges() {
        return this.charges;
    }

    /**
     * Decrement the charges of the flask by 1
     */
    public void decrementCharges() {
        if (this.charges > NO_CHARGES_LEFT) {
            this.charges--;
        }
    }

    /**
     * Consume the consumable by the actor
     * @param actor the actor that consumes the consumable
     */
    @Override
    public abstract void consume(Actor actor);

    /**
     * Get the allowable actions that can be performed on the flask
     * @param actor the actor that is performing the action
     * @return a list of allowable actions that can be performed on the flask
     */
    @Override
    public ActionList allowableActions(Actor actor){
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return actions;
    }

}
