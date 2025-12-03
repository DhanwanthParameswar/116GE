package app.gameengine.model.gameobjects;

import app.gameengine.Game;
import app.gameengine.Level;

public abstract class Collectible extends StaticGameObject {
    private Game game;
    private String itemID;

    public Collectible(double x, double y, Game game, String itemID) {
        super(x, y);
        this.game = game;
        this.itemID = itemID;
    }

    public String getItemID() {
        return itemID;
    }

    public abstract void use(Level level);

    @Override
    public void collideWithDynamicObject(DynamicGameObject obj) {
        if (obj.isPlayer()) {
            game.getPlayer().addInventoryItem(this);
            this.destroy();
        }
    }

	@Override
	public boolean isSolid() {
		return false;
	}
}
