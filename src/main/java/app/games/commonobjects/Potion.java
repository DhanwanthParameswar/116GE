package app.games.commonobjects;

import app.display.common.SpriteLocation;
import app.gameengine.model.gameobjects.DynamicGameObject;
import app.gameengine.model.gameobjects.StaticGameObject;

public class Potion extends StaticGameObject {
    private int healAmt;
    public Potion(double x, double y, int heal) {
        super(x, y);
        this.spriteSheetFilename = "MiniWorldSprites/User Interface/Icons-Essentials.png";
        if (heal >= 0) {
            this.defaultSpriteLocation = new SpriteLocation(0, 1);
        } else {
            this.defaultSpriteLocation = new SpriteLocation(1, 1);
        }
        this.healAmt = heal;
    }

    public int getHealAmount() {
        return healAmt;
    }

    @Override
    public void collideWithDynamicObject(DynamicGameObject obj){
        if(obj.isPlayer()){
            if (healAmt >= 0) {
                obj.setHP(obj.getHP() + healAmt);
            }
            else {
                obj.takeDamage(-healAmt);
            }
            this.destroy();
        }
    }

    @Override
    public boolean isSolid() {
        return false;
    }
}
