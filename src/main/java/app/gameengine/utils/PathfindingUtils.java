package app.gameengine.utils;

import app.gameengine.Level;
import app.gameengine.model.datastructures.LinkedListNode;
import app.gameengine.model.gameobjects.GameObject;
import app.gameengine.model.physics.Vector2D;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Vector;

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

    public static LinkedListNode<Vector2D> findPathAvoidWalls(Level level, Vector2D start, Vector2D end) {
        int sX = (int) start.getX();
        int sY = (int) start.getY();
        int eX = (int) end.getX();
        int eY = (int) end.getY();

        if (isBlocked(level, sX, sY) || isBlocked(level, eX, eY)) return null;

        Queue<Vector2D> queue = new LinkedList<>();
        boolean[][] visited = new boolean[level.getWidth()][level.getHeight()];
        HashMap<Vector2D, Vector2D> parents = new HashMap<>();

        queue.add(new Vector2D(sX, sY));
        visited[sX][sY] = true;
        Vector2D endpoint = null;

        while (!queue.isEmpty()) {
            Vector2D current = queue.poll();
            int cX = (int) current.getX();
            int cY = (int) current.getY();
            if(cX == eX && cY == eY) {
                endpoint = current;
                break;
            }

            Vector2D up = new Vector2D(cX, cY - 1);
            Vector2D down = new Vector2D(cX, cY + 1);
            Vector2D left = new Vector2D(cX - 1, cY);
            Vector2D right = new Vector2D(cX + 1, cY);
            Vector2D[] neighbors = {up, down, left, right};

            for(Vector2D neighbor : neighbors) {
                int nX = (int)neighbor.getX();
                int nY = (int)neighbor.getY();
                if (GameUtils.isInBounds(level, neighbor) && !visited[nX][nY] && !isBlocked(level, nX, nY)) {
                    queue.add(neighbor);
                    visited[nX][nY] = true;
                    parents.put(neighbor, current);
                }
            }

        }

        if (endpoint == null) {
            return null;
        } else {
            LinkedListNode<Vector2D> head = null;
            Vector2D current = endpoint;
            while (current != null) {
                head = new LinkedListNode<>(current, head);
                current = parents.get(current);
            }
            return head;
        }
    }

    private static boolean isBlocked(Level level, int x, int y) {
        if ( x<0 || y<0 || x>=level.getWidth() || y>=level.getHeight()) return true;

        for (GameObject obj : level.getStaticObjects()) {
            if (obj.isSolid()) {
                Vector2D loc = obj.getLocation();
                if ((int)loc.getX()==x && (int)loc.getY()==y)  return true;
            }
        }
        for (GameObject obj : level.getDynamicObjects()) {
            if (obj.isSolid()) {
                Vector2D loc = obj.getLocation();
                if ((int)loc.getX()==x && (int)loc.getY()==y)  return true;
            }
        }
        return false;
    }




}
