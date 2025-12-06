package app.games.topdownobjects;

import app.display.common.SpriteLocation;
import app.gameengine.model.ai.Decision;
import app.gameengine.model.ai.DecisionTree;
import app.gameengine.model.ai.roguelike.MoveTowardPlayer;
import app.gameengine.model.ai.roguelike.ShootPlayer;
import app.gameengine.model.datastructures.BinaryTreeNode;
import app.gameengine.model.gameobjects.Agent;
import app.gameengine.model.gameobjects.DynamicGameObject;

public class Tower extends Agent {

    public final int damage = 5;

    public Tower(double x, double y) {
        super(x, y, 10);
        this.spriteSheetFilename = "MiniWorldSprites/Buildings/Lime/LimeTower.png";
        this.defaultSpriteLocation = new SpriteLocation(0, 1);
        BinaryTreeNode<Decision> root = new BinaryTreeNode<>(new ShootPlayer(this, "Move", 1.5), null, null);
        DecisionTree tree = new DecisionTree(root);
        this.setDecisionTree(tree);
    }

    @Override
    public boolean isSolid(){
        return true;
    }

    @Override
    public void takeDamage(int damage) {
        // Tower is indestructible
    }

    @Override
    public void setHP(int hp) {
        // Tower is indestructible
    }

    @Override
    public void setLocation(double x, double y) {
        // Tower cannot move
    }

    @Override
    public void setVelocity(double x, double y) {
        // Tower cannot move
    }

    @Override
    public void collideWithDynamicObject(DynamicGameObject otherObject) {
        if (otherObject.isPlayer()) {
            otherObject.takeDamage(5);
        }
    }
}
