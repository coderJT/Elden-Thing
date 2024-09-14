package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.Gate;

import java.util.List;

public class EnterAction extends Action {

    private final List<GameMap> nextMaps;

    public EnterAction(List<GameMap> nextMaps) {
        this.nextMaps = nextMaps;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        map.removeActor(actor);
        if (nextMaps.size() == 1) {
            GameMap nextMap = nextMaps.get(0);
            for (int x: nextMap.getXRange()) {
                for (int y: nextMap.getYRange()) {
                    if (nextMap.at(x,y).getGround().equals(Gate.class)) {
                        nextMap.addActor(actor, new Location(nextMap, x, y));
                        return actor + "enter" + nextMap;
                    }
                }
            }
        }
        return "";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + "enter Gate";
    }
}
