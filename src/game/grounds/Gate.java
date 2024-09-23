package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.EnterAction;
import game.utils.Ability;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A class that represents a Gate
 * Created by:
 * @author Bryan Lau
 */
public class Gate extends Ground {

    /**
     * A map that stores the maps and their connected maps
     */
    public static final Map<GameMap, List<GameMap>> MAPS = new HashMap<>();

    /**
     * Constructor
     * @param currentMap the current map
     * @param nextMaps the maps connected to the current map
     */
    public Gate(GameMap currentMap, List<GameMap> nextMaps) {
        super('H', "gate");
        MAPS.put(currentMap, nextMaps);
    }

    /**
     * Constructor
     * @param currentMap the current map
     * @param nextMap one map that connects with the current map
     */
    public Gate(GameMap currentMap, GameMap nextMap) {
        super('H', "gate");
        List<GameMap> oneMap = new ArrayList<>();
        oneMap.add(nextMap);
        MAPS.put(currentMap, oneMap);
    }

    /**
     * Allows Gate to be interacted with actor
     * @param actor     the Actor acting
     * @param location  the current Location
     * @param direction the direction of the Ground from the Actor
     * @return a list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        if (actor.hasCapability(Ability.CAN_ENTER_MAPS)) {
            return new ActionList(new EnterAction());
        }

        return super.allowableActions(actor, location, direction);
    }

    /**
     * Only actor that can go through different maps can enter the gate
     * @param actor the Actor to check
     * @return boolean value
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        if (actor.hasCapability(Ability.CAN_ENTER_MAPS)) {
            return true;
        }

        return false;
    }
}
