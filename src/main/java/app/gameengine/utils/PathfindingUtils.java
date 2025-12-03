package app.gameengine.utils;

import app.gameengine.model.datastructures.LinkedListNode;
import app.gameengine.model.physics.Vector2D;

public class PathfindingUtils {
    public static LinkedListNode<Vector2D> findPath(Vector2D start, Vector2D end) {
        Vector2D startTile = Vector2D.floor(start);
        Vector2D endTile = Vector2D.floor(end);

        Vector2D current = startTile;

        LinkedListNode<Vector2D> head = new LinkedListNode<>(current, null);
        LinkedListNode<Vector2D> tail = head;
        while (current.getX() != endTile.getX() || current.getY() != endTile.getY()) {
            Vector2D next;

            if(current.getX() != endTile.getX()) {
                if (current.getX() < endTile.getX()) {
                    next = new Vector2D(current.getX() + 1, current.getY());
                }
                else{
                    next = new Vector2D(current.getX() - 1, current.getY());
                }
            }
            else {
                if (current.getY() < endTile.getY()) {
                    next = new Vector2D(current.getX(), current.getY() +1);
                }
                else {
                    next = new Vector2D(current.getX(), current.getY() - 1);
                }
            }

            current = next;
            LinkedListNode<Vector2D> newTile = new LinkedListNode<>(current,null);
            tail.setNext(newTile);
            tail = newTile;
        }

        return head;

    }


}
