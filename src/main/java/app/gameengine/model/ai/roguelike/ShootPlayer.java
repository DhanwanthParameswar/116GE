package app.gameengine.model.ai.roguelike;

import app.gameengine.Level;
import app.gameengine.model.ai.Decision;
import app.gameengine.model.gameobjects.Agent;
import app.gameengine.model.physics.Vector2D;
import app.gameengine.utils.Timer;
import app.games.topdownobjects.EnemyArrowProjectile;

public class ShootPlayer extends Decision {
    private Timer timer;

    public ShootPlayer(Agent agent, String name, double interval) {
        super(agent, name);
        this.timer = new Timer(interval);
    }
    @Override
    public boolean decide(double time, Level level) {
        return false;
    }
    @Override
    public void doAction(double time, Level level) {
        Agent agent = getAgent();
        agent.setVelocity(0,0);
        if(timer.tick(time)){
            Vector2D ploc = level.getPlayer().getLocation();
            Vector2D mloc = agent.getLocation();
            Vector2D direction = Vector2D.sub(ploc, mloc);
            direction.normalize();
            agent.setOrientation(direction.getX(), direction.getY());
            agent.fireProjectile(new EnemyArrowProjectile(0,0), 10, level);
        }
    }
}
