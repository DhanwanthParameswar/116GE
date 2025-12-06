package app.gameengine.model.ai.roguelike;

import app.gameengine.Level;
import app.gameengine.model.ai.Decision;
import app.gameengine.model.gameobjects.Agent;
import app.gameengine.model.physics.Vector2D;
import app.gameengine.utils.Timer;
import app.games.topdownobjects.EnemyHomingProjectile;

public class ShootHomingProjectile extends Decision {
    private Timer timer;

    public ShootHomingProjectile(Agent agent, String name, double cooldown) {
        super(agent, name);
        this.timer = new Timer(cooldown);
    }

    @Override
    public boolean decide(double time, Level level) {
        return false;
    }

    @Override
    public void doAction(double time, Level level) {
        Agent agent = getAgent();
        agent.setVelocity(0, 0);
        if (timer.tick(time)) {
            Vector2D playerLoc = level.getPlayer().getLocation();
            Vector2D myLoc = agent.getLocation();
            Vector2D direction = Vector2D.sub(playerLoc, myLoc);
            direction.normalize();
            agent.setOrientation(direction.getX(), direction.getY());
            agent.fireProjectile(new EnemyHomingProjectile(0,0), 10, level);
        }
    }
}
