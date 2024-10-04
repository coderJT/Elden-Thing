package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.utils.Ability;
import game.utils.Status;

/**
 * A class that represents the attack behaviour.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-09-02
 */
public class AttackBehaviour implements Behaviour {

    /**
     * The target of the attack behaviour
     */
    private final Actor target;

    /**
     * The maximum distance between the actor and the target to attack the target
     */
    private final int ADJACENT_DISTANCE = 1;

    /**
     * The distance indicating no distance
     */
    private final int NO_DISTANCE = 0;

    /**
     * Constructor.
     * @param target the target actor that the actor will attack
     */
    public AttackBehaviour(Actor target) {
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

//        Location actorLocation = map.locationOf(actor);
//        Location targetLocation = map.locationOf(target);
//
//        int horizontalDistance = Math.abs(actorLocation.x() - targetLocation.x());
//        int verticalDistance = Math.abs(actorLocation.y() - targetLocation.y());
//
//        // check if the target is at the surroudings of the actor in the same game map
//        if ((horizontalDistance <= ADJACENT_DISTANCE && verticalDistance <= ADJACENT_DISTANCE)
//                && !(horizontalDistance == NO_DISTANCE && verticalDistance == NO_DISTANCE)
//               && (map.locationOf(actor).map() == map.locationOf(target).map())) {
//            //target.addCapability(Status.FOLLOWED_BY_ENEMY);
//            actor.addCapability(Status.FOLLOWING_PLAYER);
//            AttackAction attackAction = new AttackAction(target);
//            // return actor.getIntrinsicWeapon().attack(actor, target, map);
//            return attackAction;
//        }
//        return null;
        Location here = map.locationOf(actor);

        for (Exit exit: here.getExits()) {
            Location destination = exit.getDestination();
            if (destination.containsAnActor() && destination.getActor().equals(target)
                && map.locationOf(actor) == map.locationOf(target)) {
                return new AttackAction(destination.getActor());
            }
        }
        return null;
    }

}
