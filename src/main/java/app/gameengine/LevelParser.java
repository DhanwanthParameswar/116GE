package app.gameengine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;

import app.display.common.Background;
import app.gameengine.model.gameobjects.DynamicGameObject;
import app.gameengine.model.gameobjects.StaticGameObject;
import app.games.commonobjects.*;
import app.games.mario.*;
import app.games.roguelikeobjects.DirectionalWall;
import app.games.roguelikeobjects.Marker;
import app.games.roguelikeobjects.RoguelikeLevel;
import app.games.topdownobjects.*;

/**
 * Static class for creating levels from formatted csv files.
 */
public class LevelParser {

    public static ArrayList<ArrayList<String>> readFile(String path) {
        try {
            ArrayList<String> lines = new ArrayList<>(Files.readAllLines(Paths.get("data/levels/" + path)));
            ArrayList<ArrayList<String>> linesSplit = new ArrayList<>();
            for (String line : lines) {
                linesSplit.add(new ArrayList<>(Arrays.asList(line.split(","))));
            }
            return linesSplit;
        } catch (IOException e) {
            return new ArrayList<ArrayList<String>>();
        }
    }

    /**
     * Parse the csv file at the given location within the levels directory, and
     * return the level which that file represents.
     * 
     * @param game the game the level will be part of
     * @param path the path within the levels directory to the level
     * @return the parsed level
     */
    public static Level parseLevel(Game game, String path) {
        ArrayList<ArrayList<String>> list = readFile(path);
        if (list.isEmpty()) return null;
        Level level;
        String levelType = list.get(0).get(0);

        if (levelType.equals("MarioLevel")) {
            level = new MarioLevel(game, Integer.parseInt(list.get(0).get(2)), Integer.parseInt(list.get(0).get(3)), list.get(0).get(1));
        }
        else if (levelType.equals("TopDownLevel")) {
            level = new TopDownLevel(game, Integer.parseInt(list.get(0).get(2)), Integer.parseInt(list.get(0).get(3)), list.get(0).get(1));
        }
        else if (levelType.equals("RoguelikeLevel")) {
            level = new RoguelikeLevel(game, Integer.parseInt(list.get(0).get(2)), Integer.parseInt(list.get(0).get(3)), list.get(0).get(1));
        }
        else {
            return null;
        }


        level.setPlayerStartLocation(Double.parseDouble(list.get(1).get(1)), Double.parseDouble(list.get(1).get(2)));
        Background bg = readBackground(list.get(2));
        level.setBackground(bg);
        for (int i = 3; i < list.size(); i++) {
            if (list.get(i).get(0).equals("StaticGameObject")) {
                StaticGameObject obj = readStaticObject(game, level, list.get(i));
                if (obj != null) level.getStaticObjects().add(obj);
            } else if (list.get(i).get(0).equals("DynamicGameObject")) {
                DynamicGameObject obj = readDynamicObject(game, level, list.get(i));
                if (obj != null) level.getDynamicObjects().add(obj);
            }
        }
        return level;
    }

    /**
     * Creates and returns a {@code Background} object as defined by the input list
     * of properties. If the first item in {@code split} must be either
     * <i>BackgroundImage</i> or <i>BackgroundTile</i>.
     * <p>
     * If the line defines a <i>BackgroundImage</i>, the following entries must all
     * be strings specifying the filepaths of those backgrounds within the
     * background directory. If multiple images are specified, they will be layered
     * back to front with evenly spaced parallax ratios from 0.0 to 1.0.
     * <p>
     * If the line defines a <i>BackgroundTile</i>, the following entries must be a
     * string specifying the filepath of that tile sprite sheet within the sprites
     * directory and two ints for the column and row within that sprite sheet, in
     * that order.
     * 
     * @param split the split line from the csv file describing the object
     * @return the background that is described by {@code split}
     */
    public static Background readBackground(ArrayList<String> split) {
        switch (split.get(0)) {
            case "BackgroundImage":
                return new Background(new ArrayList<>(split.subList(1, split.size())));
            case "BackgroundTile":
            default:
                int column = Integer.parseInt(split.get(2));
                int row = Integer.parseInt(split.get(3));
                return new Background(split.get(1), column, row);
        }
    }

    /**
     * Creates and returns a {@code DynamicGameObject} as defined by the input list
     * of properties. The format of the input {@code ArrayList} is:
     * <p>
     * "DynamicGameObject,SubType,x,y,..."
     * <p>
     * Where SubType is the name of the class, x and y are the location of the
     * object, and any following items are additional constructor parameters.
     * 
     * @param game  the game this object will be a member of
     * @param level the level this object will be a member of
     * @param split the split line from the csv file describing the object
     * @return the object that is described by {@code split}
     */
    public static DynamicGameObject readDynamicObject(Game game, Level level, ArrayList<String> split) {
        double x = Double.parseDouble(split.get(2));
        double y = Double.parseDouble(split.get(3));
        switch (split.get(1)) {
            case "Demon":
                return new Demon(x, y, Integer.parseInt(split.get(4)), Integer.parseInt(split.get(5)));
            case "Tower":
                return new Tower(x, y);
            case "Goomba":
                return new Goomba(x, y);
            case "Minotaur":
                return new Minotaur(x, y, Integer.parseInt(split.get(4)), Integer.parseInt(split.get(5)));
            case "Archer":
                return new Archer(x, y, Integer.parseInt(split.get(4)), Integer.parseInt(split.get(5)));
            case "Sorcerer":
                return new Sorcerer(x, y, Integer.parseInt(split.get(4)), Integer.parseInt(split.get(5)));
            case "Koopa":
                return new Koopa(x, y);
            default:
                String line = String.join(",", split);
                System.out.println("** Dynamic object for line \"" + line + "\" could not be read **");
                return null;
        }
    }

    /**
     * Creates and returns a {@code StaticGameObject} as defined by the input list
     * of properties. The format of the input {@code ArrayList} is:
     * <p>
     * "StaticGameObject,SubType,x,y,..."
     * <p>
     * Where SubType is the name of the class, x and y are the location of the
     * object, and any following items are additional constructor parameters.
     * 
     * @param game  the game this object will be a member of
     * @param level the level this object will be a member of
     * @param split the split line from the csv file describing the object
     * @return the object that is described by {@code split}
     */
    public static StaticGameObject readStaticObject(Game game, Level level, ArrayList<String> split) {
        double x = Double.parseDouble(split.get(2));
        double y = Double.parseDouble(split.get(3));
        switch (split.get(1)) {
            case "Flag":
                return new Flag(x, y, game);
            case "PipeEnd":
                return new PipeEnd(x, y);
            case "PipeStem":
                return new PipeStem(x, y);
            case "HiddenBlock":
                return new HiddenBlock(x, y);
            case "QuestionBlock":
                return new QuestionBlock(x, y);
            case "Ground":
            case "Bricks":
            case "Block":
                return new Block(x, y, split.get(1));
            case "Wall":
                return new Wall(x, y);
            case "DirectionalWall":
                return new DirectionalWall(x, y, level);
            case "Goal":
                return new Goal(x, y, game);
            case "InfoNode":
                return new InfoNode(x, y, split.get(4));
            case "AxePickup":
                return new AxePickup(x, y, game);
            case "MagicPickup":
                return new MagicPickup(x, y, game);
            case "PotionPickup":
                return new PotionPickup(x, y, Integer.parseInt(split.get(4)), game);
            case "Spike":
                return new Spike(x, y);
            case "Potion":
                return new Potion(x, y, Integer.parseInt(split.get(4)));
            case "Marker":
                return new Marker(x, y, split.get(4));
            default:
                String line = String.join(",", split);
                System.out.println("** Static object for line \"" + line + "\" could not be read **");
                return null;
        }
    }

}
