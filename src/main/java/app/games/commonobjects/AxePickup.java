package app.games.commonobjects;

import app.gameengine.Game;
import app.display.common.SpriteLocation;
import app.gameengine.Level;
import app.gameengine.model.gameobjects.Collectible;
import app.gameengine.utils.Timer;

public class AxePickup extends Collectible {
    private Timer timer;

    public AxePickup(double x, double y, Game game) {
        super(x, y, game, "Axe");
        this.spriteSheetFilename = "MiniWorldSprites/Objects/Axe.png";
        this.defaultSpriteLocation = new SpriteLocation(0, 0);
        this.timer = new Timer(0.25);
    }

    public Timer getTimer() {
        return timer;
    }

    @Override
    public boolean isSolid() {
        return false;
    }

    public void use(Level level) {
        if(timer.check()) {
            level.getPlayer().fireProjectile(new PlayerAxeProjectile(0, 0), 5, level);
        }
    }

    public void update(double time, Level level) {
        super.update(time, level);
        timer.advance(time);
    }

}
