package app.gameengine.model.ai.roguelike;

import app.gameengine.Level;
import app.gameengine.model.ai.Decision;
import app.gameengine.model.gameobjects.Agent;
import app.gameengine.model.physics.Vector2D;

public class NearPlayer extends Decision {
    private double threshold;
    public NearPlayer(Agent agent, String name, double threshold) {
        super(agent, name);
        this.threshold = threshold;
    }

    @Override
    public boolean decide(double time, Level level) {
        double dist = Vector2D.euclideanDistance(getAgent().getLocation(), level.getPlayer().getLocation());
        return dist <= threshold;
     }

    @Override
     public void doAction(double time, Level level) {}
}
