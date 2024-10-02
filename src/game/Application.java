package game;

import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.FurnaceGolem;
import game.actors.Player;
import game.consumables.FlaskOfHealing;
import game.consumables.FlaskOfRejuvenation;
import game.consumables.ShadowtreeFragment;
import game.grounds.Dirt;
import game.grounds.Floor;
import game.grounds.Puddle;
import game.grounds.Wall;
import game.utils.FancyMessage;
import game.weapons.GreatKnife;
import game.weapons.LifeStealWeaponArt;
import game.weapons.QuickStepWeaponArt;
import game.weapons.ShortSword;

/**
 * The main class to start the game.
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-08-27
 */
public class Application {

    /**
     * The main method to start the game.
     * @param args The arguments passed to the application.
     */
    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Dirt(),
                new Wall(), new Floor(), new Puddle());

        List<String> map = Arrays.asList(
                "..........~~~~~~~...~~~~~~~......~...........",
                "~..........~~~~~....~~~~~~...................",
                "~~.........~~~~.....~~~~~~...................",
                "~~~..#####..~~.....~~~~~~~...................",
                "~~~..#___#........~~~~~~~~~..................",
                "~~~..#___#.......~~~~~~.~~~..................",
                "~~~..##_##......~~~~~~.......................",
                "~~~~...........~~~~~~~...........~~..........",
                "~~~~~.........~~~~~~~~.......~~~~~~~.........",
                "~~~~~~.......~~~~~~~~~~.....~~~~~~~~.........");

        GameMap gameMap = new GameMap("Gravesite Plain", groundFactory, map);

        // manually put 5 instances of the Shadowtree Fragment in the game map
        gameMap.at(8,2).addItem(new ShadowtreeFragment());
        gameMap.at(15,5).addItem(new ShadowtreeFragment());
        gameMap.at(26,8).addItem(new ShadowtreeFragment());
        gameMap.at(40,9).addItem(new ShadowtreeFragment());
        gameMap.at(39,7).addItem(new ShadowtreeFragment());

        // add the Short Sword, Great Knife, Flask of Rejuvenation and Flask of Healing into the small shack of the game map
        gameMap.at(6,4).addItem(new GreatKnife(new LifeStealWeaponArt()));
        gameMap.at(8, 4).addItem(new GreatKnife(new QuickStepWeaponArt()));
        gameMap.at(8,4).addItem(new ShortSword(new QuickStepWeaponArt()));
        gameMap.at(6,5).addItem(new FlaskOfHealing());
        gameMap.at(8,5).addItem(new FlaskOfRejuvenation());


        world.addGameMap(gameMap);

        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        Player player = new Player("Tarnished", '@', 150, 100, 5);
        world.addPlayer(player, gameMap.at(7, 4));

        gameMap.at(42, 4).addActor(new FurnaceGolem(player));

        world.run();
    }
}
