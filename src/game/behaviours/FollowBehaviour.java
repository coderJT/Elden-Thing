package game.behaviours;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Behaviour;
import game.utils.Status;
import edu.monash.fit2099.engine.displays.Display;

/**
 * A class that represents the behaviour of an Actor following another Actor.
 * Adapted from Mars demo code.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-09-02
 */
public class FollowBehaviour implements Behaviour {

    /**
     * The Actor that the subject is following
     */
    private final Actor target;

    /**
     * Constructor.
     * @param subject the target actor being followed
     */
    public FollowBehaviour(Actor subject) {
        this.target = subject;
    }

    /**
     * Get the action that the Actor will perform to follow the target Actor. Adapted from Mars demo code.
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return the action that the Actor will perform to follow the target Actor
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        if(!map.contains(target) || !map.contains(actor)) {
            return null;
        }

        Location here = map.locationOf(actor);
        Location there = map.locationOf(target);

        int currentDistance = distance(here, there);

        if (actor.hasCapability(Status.FOLLOWING_PLAYER)){
            Display display = new Display();
            display.print(toString(actor));
            for (Exit exit : here.getExits()) {
                Location destination = exit.getDestination();
                if (destination.canActorEnter(actor)) {
                    int newDistance = distance(destination, there);
                    if (newDistance < currentDistance) {
                        return new MoveActorAction(destination, exit.getName());
                    }
                }
            }
        }

        return null;
    }

    /**
     * Compute the Euclidean distance between two locations.
     *
     * @param a the first location
     * @param b the second location
     * @return the Euclidean distance between a and b.
     */
    private int distance(Location a, Location b) {
        int dx = a.x() - b.x();
        int dy = a.y() - b.y();
        return (int) Math.sqrt(dx * dx + dy * dy);
    }

    public String toString(Actor actor) {
    	return actor + " is following " + target;
    }
}
