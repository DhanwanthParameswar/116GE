package app.gameengine.model.ai.roguelike;

import app.gameengine.Level;
import app.gameengine.model.ai.Decision;
import app.gameengine.model.gameobjects.Agent;

import static app.gameengine.utils.PathfindingUtils.findPathAvoidWalls;

public class MoveTowardPlayerAvoidWalls extends Decision {
    public MoveTowardPlayerAvoidWalls(Agent agent, String name) {
        super(agent, name);
    }

    @Override
    public boolean decide(double time, Level level) {
        return false;
    }

    @Override
    public void doAction(double time, Level level) {
        if(getAgent().getPath() == null){
            getAgent().setPath(findPathAvoidWalls(level, getAgent().getLocation(), level.getPlayer().getLocation()));
        }else{
            getAgent().followPath(time);
        }
    }
}
