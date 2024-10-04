package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.Gate;
import game.utils.Ability;

import java.util.List;
import java.util.Random;

/**
 * Class representing an action to enter
 * @author Bryan Lau
 */
public class EnterAction extends Action {

    /**
     * Constructor
     */
    public EnterAction() {};

    /**
     * Move actor to the next map
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A description of the outcome
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        List<GameMap> nextMaps = Gate.MAPS.get(map);
        GameMap nextMap;

        if (nextMaps.size() == 1) {
            nextMap = nextMaps.get(0);
        } else if (nextMaps.size() > 1) {
            Random rand = new Random();
             int randomIndex = rand.nextInt(nextMaps.size());
             nextMap = nextMaps.get(randomIndex);
        } else {
            nextMap = null;
        }

        if (nextMap != null) {
            for (int x : nextMap.getXRange()) {
                for (int y : nextMap.getYRange()) {
                    if (nextMap.at(x, y).getGround().getClass().equals(Gate.class) && !nextMap.at(x, y).containsAnActor()) {
                        map.removeActor(actor);
                        nextMap.addActor(actor, nextMap.at(x, y));
                        return actor + " enters " + nextMap;
                    }
                }
            }
        }
        return "Gate has been blocked at " + nextMap;
    }

    /**
     * Description of the action in the menu
     * @param actor The actor performing the action.
     * @return a string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " enter Gate";
    }
}
