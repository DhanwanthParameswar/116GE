package app.gameengine.model.gameobjects;

import app.gameengine.Level;
import app.gameengine.model.ai.DecisionTree;
import app.gameengine.model.datastructures.LinkedListNode;
import app.gameengine.model.physics.Vector2D;

import static app.gameengine.model.physics.Vector2D.euclideanDistance;

/**
 * A {@link DynamicGameObject} capable of thinking.
 * <p>
 * This class adds onto its parent's abilities by defining methods that allow it
 * to choose and move along paths.
 * 
 * @see DynamicGameObject
 * @see LinkedListNode
 * @see Vector2D
 */
public abstract class Agent extends DynamicGameObject {

    protected double movementSpeed = 1.0;
    private LinkedListNode<Vector2D> path;
    private DecisionTree decisionTree = null;

    public DecisionTree getDecisionTree() {
        return decisionTree;
    }

    public void setDecisionTree(DecisionTree decisionTree) {
        this.decisionTree = decisionTree;
    }

    @Override
    public void update(double dbl, Level level) {
        super.update(dbl, level);
        if (decisionTree != null) decisionTree.traverse(dbl, level);
    }

    /**
     * Constructs an agent with the given location and max HP
     * 
     * @param x     the x location of the object
     * @param y     the y location of the object
     * @param maxHP the maximum HP of the object
     */
    public Agent(double x, double y, int maxHP) {
        super(x, y, maxHP);
    }

    public LinkedListNode<Vector2D> getPath() {
        return path;
    }

    public void setPath(LinkedListNode<Vector2D> path) {
        this.path = path;
    }

    public double getMovementSpeed() {
        return this.movementSpeed;
    }

    public void setMovementSpeed(double speed) {
        this.movementSpeed = speed;
    }

    public void followPath(double dt) {
        if (path == null) {
            setVelocity(0.0, 0.0);
            return;
        }

        Vector2D loc = getLocation();
        Vector2D target = path.getValue();

        double distance = euclideanDistance(loc,target);
        double amt = movementSpeed * dt;

        if (distance <= amt) {
            setLocation(target.getX(), target.getY());
            path = path.getNext();
            setVelocity(0.0, 0.0);
            return;
        }

        if(loc.getX() < target.getX()) {
            setVelocity(movementSpeed, 0.0);
            setOrientation(1.0, 0.0);
        }
        else if(loc.getX() > target.getX()) {
            setVelocity(-movementSpeed, 0.0);
            setOrientation(-1.0, 0.0);
        }
        else if(loc.getY() < target.getY()) {
            setVelocity(0.0, movementSpeed);
            setOrientation(0.0, 1.0);
        }
        else if (loc.getY() > target.getY()) {
            setVelocity(0.0, -movementSpeed);
            setOrientation(0.0, -1.0);
        }

    }

    @Override
    public void reset() {
        super.reset();
        this.path = null;
    }

}
