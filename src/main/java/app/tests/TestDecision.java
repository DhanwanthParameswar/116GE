package app.tests;

import app.gameengine.Level;
import app.gameengine.model.ai.Decision;
import app.gameengine.model.gameobjects.Agent;

public class TestDecision extends Decision {
    private boolean result;
    private boolean used;

    public TestDecision(Agent agent, String name, boolean result) {
        super(agent, name);
        this.result = result;
        this.used = false;
    }

    public boolean isUsed() {
        return used;
    }

    @Override
    public boolean decide(double dbl, Level level) {
        return result;
    }

    @Override
    public void doAction(double dbl, Level level) {
        this.used = true;
    }
}
