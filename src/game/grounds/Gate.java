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

public class Gate extends Ground {

    public static final Map<GameMap, List<GameMap>> MAPS = new HashMap<>();
    /**
     * Constructor.
     */
    public Gate(GameMap currentMap, List<GameMap> nextMaps) {
        super('H', "gate");
        MAPS.put(currentMap, nextMaps);
    }

    public Gate(GameMap currentMap, GameMap nextMap) {
        super('H', "gate");
        List<GameMap> oneMap = new ArrayList<>();
        oneMap.add(nextMap);
        MAPS.put(currentMap, oneMap);
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        if (actor.hasCapability(Ability.CAN_ENTER_MAPS)) {
            return new ActionList(new EnterAction());
        }

        return super.allowableActions(actor, location, direction);
    }

    @Override
    public boolean canActorEnter(Actor actor) {
        if (actor.hasCapability(Ability.CAN_ENTER_MAPS)) {
            return true;
        }

        return false;
    }
}
