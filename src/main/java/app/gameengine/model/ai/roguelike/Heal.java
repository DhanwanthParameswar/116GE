package app.gameengine.model.ai.roguelike;

import app.gameengine.Level;
import app.gameengine.model.ai.Decision;
import app.gameengine.model.gameobjects.Agent;
import app.gameengine.utils.Timer;

public class Heal extends Decision {

    private int healAmt;
    private Timer timer;

    public Heal(Agent agent, String name, int healAmt, double interval) {
        super(agent, name);
        this.healAmt = healAmt;
        this.timer = new Timer(interval);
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
            agent.setHP(agent.getHP() + healAmt);
        }
    }
}
