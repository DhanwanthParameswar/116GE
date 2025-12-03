package app.games.snake;

import java.util.ArrayList;

import app.display.common.Background;
import app.gameengine.Game;
import app.gameengine.Level;
import app.gameengine.model.physics.PhysicsEngine;
import app.gameengine.model.physics.Vector2D;
import app.gameengine.utils.Randomizer;
import app.gameengine.utils.Timer;

/**
 * A level within a game of snake.
 * <p>
 * This level manages logic including timing of player movement, spawning new
 * food, and keeping track of the snake positions.
 * 
 * @see Level
 * @see Snake
 * @see Food
 */
public class SnakeLevel extends Level {

    private Timer timer;
    private ArrayList<SnakeFood> food = new ArrayList<>();
    private ArrayList<SnakeBody> tail = new ArrayList<>();
    private int lengthIncrease;
    private int startingLength;
    private int numFood;

    public SnakeLevel(Game game, int size, Timer timer, String name) {
        this(game, size, timer, name, 1, 3, 1);
    }

    public SnakeLevel(Game game, int size, Timer timer, String name, int lengthIncrease, int startingLength,
            int numFood) {
        super(game, new PhysicsEngine(), size, size, name);
        this.timer = timer;
        this.lengthIncrease = lengthIncrease;
        this.startingLength = startingLength;
        this.numFood = numFood;
        this.keyboardControls = new SnakeControls(game);
        this.setBackground(new Background("snake/snakeColors.png", 3, 0));
    }

    /**
     * Returns the list of {@link SnakeFood} objects currently in the level.
     * 
     * @return the list of food
     */
    public ArrayList<SnakeFood> getFood() {
        return this.food;
    }

    /**
     * Returns the list of {@link SnakeBody} objects currently in the level. This
     * does not include the head of the snake.
     * 
     * @return the list of body segments
     */
    public ArrayList<SnakeBody> getTail() {
        return this.tail;
    }

    /**
     * Surrounds the level with {@link SnakeWall} objects, just out of bounds. This
     * is to prevent the snake from leaving the confines of the level.
     */
    public void wallOffBoundary() {
        for (int x = -1; x <= this.getWidth(); x++) {
            this.getStaticObjects().add(new SnakeWall(x, -1));
        }

        for (int x = -1; x <= this.getWidth(); x++) {
            this.getStaticObjects().add(new SnakeWall(x, this.getHeight()));
        }

        for (int y = 0; y < this.getHeight(); y++) {
            this.getStaticObjects().add(new SnakeWall(-1, y));
        }

        for (int y = 0; y < this.getHeight(); y++) {
            this.getStaticObjects().add(new SnakeWall(this.getWidth(), y));
        }
    }

    /**
     * Randomly choose a new location for food, that is not already occupied. If the
     * snake head and tail fill all available space, it will advance to the next
     * level. If there is no room to spawn food, it will do nothing.
     * <p>
     * Note that food is added to this class's list of food, as well as its list of
     * static objects.
     */
    public void spawnFood() {
        int area = this.getWidth() * this.getHeight();

        if (this.tail.size() + 1 >= area) {
            this.game.advanceLevel();
            return;
        }

        if (this.tail.size() + 1 + this.food.size() >= area) {
            return;
        }

        ArrayList<Vector2D> exceptions = new ArrayList<>();

        exceptions.add(this.getPlayer().getLocation());
        for (SnakeBody part : this.tail) {
            exceptions.add(part.getLocation());
        }

        for (SnakeFood food : this.food) {
            exceptions.add(food.getLocation());
        }

        Vector2D result = Randomizer.randomIntVector2D(new Vector2D(this.getWidth(), this.getHeight()), exceptions);

        SnakeFood newFood = new SnakeFood(result.getX(), result.getY(), this);
        this.food.add(newFood);
        this.getStaticObjects().add(newFood);
    }

    /**
     * Increase the length of the snake by creating new body segments. The amount
     * which the length increases by is determined by the lengthIncrease passed into
     * the constructor.
     * <p>
     * Note that body segments are added to this class's list of body segments, as
     * well as its list of static objects.
     */
    public void lengthenSnake() {
        for (int i = 0; i < this.lengthIncrease; i++) {
            double x;
            double y;

            if (this.tail.isEmpty()) {
                Vector2D headLocation = this.getPlayer().getLocation();
                Vector2D headOrientation = this.getPlayer().getOrientation();
                x = headLocation.getX() - headOrientation.getX();
                y = headLocation.getY() - headOrientation.getY();
            } else {
                Vector2D tailLocation = this.tail.get(0).getLocation();
                x = tailLocation.getX();
                y = tailLocation.getY();
            }

            SnakeBody newPart = new SnakeBody(x, y);
            this.tail.add(0, newPart);
            this.getStaticObjects().add(newPart);
        }
    }

    /**
     * Create the snake at the center of the level. All body segments start in a
     * stack behind the head of the snake.
     */
    public void spawnSnake() {
        for (int i = 0; i < this.startingLength - 1; i++) {
            double x;
            double y;

            Vector2D headLocation = this.getPlayer().getLocation();
            Vector2D headOrientation = this.getPlayer().getOrientation();
            x = headLocation.getX() - headOrientation.getX();
            y = headLocation.getY() - headOrientation.getY();

            SnakeBody newPart = new SnakeBody(x, y);
            this.tail.add(newPart);
            this.getStaticObjects().add(newPart);
        }
    }

    /**
     * Update the entire level according to the amount of time that has elapsed
     * since the last frame. Updates specific to snake only occur according to a
     * central timer based on movement speed. If this update does occur, keyboard
     * input is processed, and tail and player locations are adjusted accordingly.
     *
     *  update (10 CUs)
     *
     *     Part of this method is provided for you, and everything you will write will be within the if statement.
     *     You should first call processInput with a dt of 0 on the keyboardControls instance variable, to trigger any keyboard inputs since the last update.
     *     The main purpose of this method is to actually move the head and tail of the snake forward.You may notice that every SnakeBody object stays in place except for the last. You shall modify the location of that final segment to the proper place directly behind the player.
     *     Your code must handle the case where the tail is empty, and there is nothing to be moved.
     *     Regardless of the size of the tail ArrayList, the Player's location should then be incremented by the Player's orientation. Remember that the Player can be accessed with this.getPlayer().
     *     Example: If the Player's location is (4, 0), orientation is (0, 1), and tail contains SnakeBodys with locations [(0,0), (1, 0), (2, 0), (3, 0)], the Player's location would be set to (4, 1) and tail will contain SnakeBodys with locations [(1, 0), (2, 0), (3, 0), (4, 0)]. Repeating this (assuming orientation is unchanged) would result in the Player's location being set to (4, 2) and tail containing SnakeBodys with locations [(2, 0), (3, 0), (4, 0), (4, 1)].
     *     If you accomplish this, adding or removing new instances of SnakeBody, ensure that added objects are added to the level's StaticGameObjects ArrayList as well as the tail ArrayList. Removed objects must be removed from the tail ArrayList and have the destroy() method called on them. This method can (and probably should) be implemented without adding or removing SnakeBody objects.
     */
    @Override
    public void update(double dt) {
        this.food.removeIf(SnakeFood::isDestroyed);
        this.tail.removeIf(SnakeBody::isDestroyed);
        // Move body
        if (this.timer.tick(dt)) { //did option 2
            this.keyboardControls.processInput(0);

            Vector2D playerLocation = this.getPlayer().getLocation();
            Vector2D playerOrientation = this.getPlayer().getOrientation();
            double x = playerLocation.getX();
            double y = playerLocation.getY();

            if (!this.tail.isEmpty()) {
                SnakeBody i = this.tail.remove(0);
                i.setLocation(x, y);
                this.tail.add(i);
            }

            this.getPlayer().setLocation(x + playerOrientation.getX(), y + playerOrientation.getY());
        }
        super.update(dt);
    }

    @Override
    public void load() {
        super.load();
        this.food.forEach(SnakeFood::destroy);
        this.tail.forEach(SnakeBody::destroy);
        this.food.clear();
        this.tail.clear();

        this.spawnSnake();
        // Spawn food
        for (int i = 0; i < this.numFood; i++) {
            this.spawnFood();
        }
        this.wallOffBoundary();
        this.game.pause();
    }

    @Override
    public void reset() {
        this.load();
    }

    @Override
    public String getUIString() {
        return "Score: " + this.getPlayer().getHP();
    }

}
