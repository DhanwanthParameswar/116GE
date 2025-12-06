package app.tests;

import app.gameengine.Level;
import app.gameengine.model.datastructures.LinkedListNode;
import app.gameengine.model.gameobjects.Player;
import app.gameengine.model.physics.Vector2D;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestUtils {

    static final double EPSILON = 1e-5;

    public static void comparePlayers(Player expected, Player actual) {
        assertEquals(expected.getLocation().getX(), actual.getLocation().getX(), EPSILON);
        assertEquals(expected.getLocation().getY(), actual.getLocation().getY(), EPSILON);
        assertEquals(expected.getVelocity().getX(), actual.getVelocity().getX(), EPSILON);
        assertEquals(expected.getVelocity().getY(), actual.getVelocity().getY(), EPSILON);
    }

    public static void compareListsOfLevels(LinkedListNode<Level> l1, LinkedListNode<Level> l2) {
        LinkedListNode<Level> c1 = l1;
        LinkedListNode<Level> c2 = l2;

        while (c1 != null && c2 != null) {
            assertEquals(c1.getValue().getName(), c2.getValue().getName());
            c1 = c1.getNext();
            c2 = c2.getNext();
        }

        assertNull(c1);
        assertNull(c2);
    }

    public static void validatePath(LinkedListNode<Vector2D> path) {
        if (path ==null) return;

        LinkedListNode<Vector2D> current = path;
        while(current.getNext() != null) {
            Vector2D p1 = current.getValue();
            Vector2D p2 = current.getNext().getValue();
            assertEquals(p1.getX(), Math.floor(p1.getX()), 0.001);
            assertEquals(p1.getY(), Math.floor(p1.getY()), 0.001);
            double dist = Vector2D.manhattanDistance(p1, p2);
            assertEquals(1.0, dist, 0.001);
            current = current.getNext();
        }
    }
}
