package app.gameengine.model.ai.pacman;
import app.gameengine.Level;
import app.gameengine.model.ai.Decision;
import app.gameengine.model.physics.Vector2D;
import app.gameengine.utils.PacmanUtils;
import app.games.pacman.Ghost;
import app.games.pacman.PacmanGame;

import java.util.ArrayList;

public class Dead extends Decision {
    private Ghost ghost;
    private PacmanGame game;
    private Vector2D lastPosition = null;

    public Dead(Ghost ghost, PacmanGame game, String name) {
        super(ghost, name);
        this.ghost = ghost;
        this.game = game;
    }

    @Override
    public boolean decide(double time, Level level) {
        return ghost.getState().equals("Dead");
    }

    @Override
    public void doAction(double time, Level level) {
        if(PacmanUtils.canAct(ghost, time, lastPosition)) {
            Vector2D target = PacmanUtils.getHomeTarget(game.getCurrentLevel());
            ArrayList<Vector2D> validDirs = PacmanUtils.getValidDirs(game.getCurrentLevel(), ghost);
            Vector2D bestDir = PacmanUtils.getBestDirection(validDirs, ghost.getLocation(), target);

            if (bestDir != null) {
                ghost.setOrientation(bestDir.getX(), bestDir.getY());
            }

            lastPosition = Vector2D.round(ghost.getLocation());
        }

        ghost.followPath(time);
    }
}