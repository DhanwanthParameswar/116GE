package app.games.commonobjects;

import app.display.common.SpriteLocation;
import app.gameengine.Game;
import app.gameengine.Level;
import app.gameengine.model.gameobjects.Collectible;

public class PotionPickup extends Collectible {
    private final int healAmount;

    public PotionPickup(double x, double y, int heal, Game game) {
        super(x, y, game, "Health Potion");
        this.spriteSheetFilename = "MiniWorldSprites/User Interface/Icons-Essentials.png";
        this.defaultSpriteLocation = new SpriteLocation(3, 1);
        this.healAmount = heal;
    }

    public int getHealAmount() {
        return healAmount;
    }

    @Override
    public void use(Level level) {
        level.getPlayer().setHP(level.getPlayer().getHP()+healAmount);
        level.getPlayer().removeActiveItem();
    }

    @Override
    public boolean isSolid() {
        return false;
    }

}
