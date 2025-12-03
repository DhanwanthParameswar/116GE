package app.gameengine;

import app.gameengine.model.datastructures.LinkedListNode;
import app.gameengine.model.gameobjects.Player;

/**
 * A {@code Game} subclass that organizes levels linearly, such that each level
 * has a single "next" level. This is implemented using the
 * {@link LinkedListNode} class.
 * <p>
 * This class implements the functionality to advance to the next level, as well
 * as additional functionality to replace or remove levels by name.
 * 
 * @see LinkedListNode
 * @see Game
 * @see Level
 */
public class LinearGame extends Game {

    private LinkedListNode<Level> levelList;

    public LinearGame() {
        super();
    }

    public LinearGame(Player player) {
        super(player);
    }

    public LinkedListNode<Level> getLevelList() {
        return levelList;
    }

    public void setLevelList(LinkedListNode<Level> levelList) {
        this.levelList = levelList;
    }

    public void addLevel(Level level){
        if (levelList == null) {
            levelList = new LinkedListNode<>(level, null);
        } else {
            LinkedListNode<Level> current = levelList;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(new LinkedListNode<>(level, null));
        }
    }

    public void advanceLevel() {
        if (levelList == null || getCurrentLevel() == null) return;

        LinkedListNode<Level> current = levelList;

        while (current != null) {
            if (current.getValue().getName().equals(getCurrentLevel().getName())) {
                if (current.getNext() != null) {
                    loadLevel(current.getNext().getValue());
                }
                return;
            }
            current = current.getNext();
        }
    }

    public void removeLevelByName(String name){
        if(levelList == null) return;

        if(levelList.getValue().getName().equals(name)){
            levelList = levelList.getNext();
            return;
        }

        LinkedListNode<Level> current = levelList.getNext();
        LinkedListNode<Level> prev = levelList;

        while(current != null){
            if(current.getValue().getName().equals(name)){
                prev.setNext(current.getNext());
                return;
            }
            prev = current;
            current = current.getNext();
        }
    }

}
