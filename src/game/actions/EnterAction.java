package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.Gate;

import java.util.List;
import java.util.Random;

public class EnterAction extends Action {

    public EnterAction() {};

    @Override
    public String execute(Actor actor, GameMap map) {
        map.removeActor(actor);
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
                    if (nextMap.at(x, y).getGround() instanceof Gate) {
                        System.out.println(x + "," + y + ": " + nextMap.at(x, y).getGround());
                        nextMap.addActor(actor, nextMap.at(x, y));
                        return actor + " enters " + nextMap;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " enter Gate";
    }
}
