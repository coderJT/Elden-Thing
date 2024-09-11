package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.utils.Status;
import game.actions.StompAction;

/**
 * A class that represents the Stomp behaviour.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-09-02
 */
public class StompBehaviour implements Behaviour {

    /**
     * The target of the stomp behaviour
     */
    private final Actor target;

    /**
     * The maximum distance between the actor and the target to stomp the target
     */
    private final int ADJACENT_DISTANCE = 1;

    /**
     * The distance indicating no distance
     */
    private final int NO_DISTANCE = 0;

    /**
     * Constructor.
     * @param target the target actor that the actor will stomp
     */
    public StompBehaviour(Actor target) {
        this.target = target;
    }

    /**
     * Get the action that the actor will perform on the target.
     * @param actor the actor that will perform the action
     * @param map the map that the actor is on
     * @return the action that the actor will perform on the target
     */
    @Override
    public Action getAction(Actor actor, GameMap map){

        Location actorLocation = map.locationOf(actor);
        Location targetLocation = map.locationOf(target);

        int horizontalDistance = Math.abs(actorLocation.x() - targetLocation.x());
        int verticalDistance = Math.abs(actorLocation.y() - targetLocation.y());

        if ((horizontalDistance <= ADJACENT_DISTANCE && verticalDistance <= ADJACENT_DISTANCE) && !(horizontalDistance == NO_DISTANCE && verticalDistance == NO_DISTANCE)) {
            target.addCapability(Status.FOLLOWED_BY_ENEMY);
            return new StompAction(this.target);
        }
        return null;
    }

}
