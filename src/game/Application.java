package game;

import java.util.ArrayList;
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
import game.grounds.*;
import game.utils.FancyMessage;
import game.weapons.GreatKnife;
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
                new Wall(), new Floor(), new Puddle(), new PoisonSwamp());

        List<String> gravesite = Arrays.asList(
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

        GameMap gravesitePlain = new GameMap("Gravesite Plain", groundFactory, gravesite);

        List<String> tower = Arrays.asList(
                "###########........................##########",
                "#____#____#......................._____#____#",
                "#____#_.._#.#...~~~.......~~~....#____#____##",
                "###_~~____###...~~~..~~~..~~~...####______###",
                "###...____###..~~~~..~~~~..~~~...######_____#",
                "##~~###..####..~~~...~~~.....~~~..####..#####",
                "##__.....####..~~~.~~~~~..~~~....#####____###",
                "###..##..##.#..~~..~~~~~..~~~~....####~..####",
                "#....__..__.#..~~..~~~~~~..~~....__~~~~######",
                "###########....................##############"
        );

        GameMap beluratTower = new GameMap("Belurat, Tower Settlement", groundFactory, tower);

        List<String> sewers = Arrays.asList(
                "##++++++#####++++++++~~~~~++++",
                "##+++++++###+++++++++~~~~~++++",
                "##++++++++++++++++++~~~~~~~++~",
                "###+++++++++++++++.~~~~~~~~.~~",
                "~~~~~.+++++~~~++++~~~~~~~~~..~",
                "~~~~~~~~~~~~~~~++++~~~~+++~...",
                "~~~~+~~~~~~~~~~+++++~~~~~~~###",
                "+~~~~++####~~~~~++++##.~++~###",
                "++~~+++#####~~~~~++###++~~~###",
                "+~~++++######~~~~++###++~~~###"
        );

        GameMap beluratSewers = new GameMap("Belurat Sewers", groundFactory, sewers);

        List<GameMap> nextMaps = new ArrayList<>();
        nextMaps.add(beluratTower);
        nextMaps.add(beluratSewers);

        gravesitePlain.at(44,4).setGround(new Gate(gravesitePlain, nextMaps));
//        gravesitePlain.at(7,6).setGround(new Gate(gravesitePlain, nextMaps));

        beluratTower.at(0, 8).setGround(new Gate(beluratTower, gravesitePlain));
        beluratSewers.at(0, 4).setGround(new Gate(beluratSewers, gravesitePlain));


        // manually put 5 instances of the Shadowtree Fragment in the game map
        gravesitePlain.at(8,2).addItem(new ShadowtreeFragment());
        gravesitePlain.at(15,5).addItem(new ShadowtreeFragment());
        gravesitePlain.at(26,8).addItem(new ShadowtreeFragment());
        gravesitePlain.at(40,9).addItem(new ShadowtreeFragment());
        gravesitePlain.at(39,7).addItem(new ShadowtreeFragment());

        // add the Short Sword, Great Knife, Flask of Rejuvenation and Flask of Healing into the small shack of the game map
        gravesitePlain.at(6,4).addItem(new GreatKnife());
        gravesitePlain.at(8,4).addItem(new ShortSword());
        gravesitePlain.at(6,5).addItem(new FlaskOfHealing());
        gravesitePlain.at(8,5).addItem(new FlaskOfRejuvenation());


        world.addGameMap(gravesitePlain);
        world.addGameMap(beluratTower);
        world.addGameMap(beluratSewers);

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
        world.addPlayer(player, gravesitePlain.at(7, 4));

        gravesitePlain.at(42, 4).addActor(new FurnaceGolem(player));

        world.run();

        for (String line : FancyMessage.YOU_DIED.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}
