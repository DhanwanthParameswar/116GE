package app.games.commonobjects;

import app.display.common.SpriteLocation;
import app.gameengine.model.gameobjects.DynamicGameObject;
import app.gameengine.model.gameobjects.StaticGameObject;
import app.gameengine.model.physics.Hitbox;

/**
 * A {@code StaticGameObject} that prevents collision by moving any
 * {@code DynamicGameObject}s that collide with it.
 */
public class Wall extends StaticGameObject {

    public Wall(double x, double y) {
        super(x, y);
        this.spriteSheetFilename = "MiniWorldSprites/Ground/Cliff.png";
        this.defaultSpriteLocation = new SpriteLocation(3, 0);
    }

    @Override
    public void collideWithDynamicObject(DynamicGameObject otherObject) {
        Hitbox wallHitbox = this.getHitbox();
        Hitbox otherHitbox = otherObject.getHitbox();

        double x1 = wallHitbox.getLocation().getX();
        double y1 = wallHitbox.getLocation().getY();
        double w1 = wallHitbox.getDimensions().getX();
        double h1 = wallHitbox.getDimensions().getY();
        double x2 = otherHitbox.getLocation().getX();
        double y2 = otherHitbox.getLocation().getY();
        double w2 = otherHitbox.getDimensions().getX();
        double h2 = otherHitbox.getDimensions().getY();
        double right1 = x1+w1;
        double bottom1 = y1+h1;
        double right2 = x2+w2;
        double bottom2 = y2+h2;

        double overlapX = Math.min(right1 - x2, right2 - x1);
        double overlapY = Math.min(bottom1 - y2, bottom2 - y1);

        if (overlapX <= 0 || overlapY <= 0) {
            return;
        }

        if (overlapX < overlapY) {
            if (x2 < x1) {
                otherObject.setLocation(otherObject.getLocation().getX() - overlapX, otherObject.getLocation().getY());
            } else {
                otherObject.setLocation(otherObject.getLocation().getX() + overlapX, otherObject.getLocation().getY());
            }
            otherObject.getVelocity().setX(0);
        } else {
            if (y2 < y1) {
                otherObject.setLocation(otherObject.getLocation().getX(), otherObject.getLocation().getY() - overlapY);
            } else {
                otherObject.setLocation(otherObject.getLocation().getX(), otherObject.getLocation().getY() + overlapY);
            }
            otherObject.getVelocity().setY(0);
        }
    }

}
