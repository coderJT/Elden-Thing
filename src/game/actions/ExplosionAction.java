package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.utils.Ability;
import game.grounds.Fire;


/**
 * Class representing an action of explosion.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-09-02
 */
public class ExplosionAction extends Action {

    /**
     * The Actor that is the source of the explosion
     */
    private final Actor source;

    /**
     * The collateral damage dealt by the explosion
     */
    private final int COLLATERAL_DAMAGE = 50;

    /**
     * Constructor.
     *
     * @param source the Actor that is the source of the explosion
     */
    public ExplosionAction(Actor source) {
        this.source = source;
    }

    /**
     * Execute the explosion action.
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a description of the action after it is processed
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        Location sourceLocation = map.locationOf(source);
        String result = actor + "'s stomp attack results in an explosion, burning the surrounding area.";

        for (Exit exit : sourceLocation.getExits()) {
            Location destination = exit.getDestination();

            if (destination.containsAnActor()) {
                Actor target = destination.getActor();
                target.hurt(COLLATERAL_DAMAGE);
                if (!target.isConscious()) {
                    result += "\n" + target.unconscious(actor, map);
                }
            }

            if (destination.getGround().hasCapability(Ability.BURNABLE)){
                Ground previousGround = destination.getGround();
                destination.setGround(new Fire(previousGround, map));
            }
        }
        return result;
    }

    /**
     * Returns a description of the explosion action.
     * @param actor The actor performing the action.
     * @return a string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + "'s stomp attack results in shockwave in the surrounding areas.";
    }
}
