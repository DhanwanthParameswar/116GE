package app.gameengine.model.ai;

import app.gameengine.Level;
import app.gameengine.model.datastructures.BinaryTreeNode;

public class DecisionTree {
    private BinaryTreeNode<Decision> root;

    public DecisionTree(BinaryTreeNode<Decision> root) {
        this.root = root;
    }

    public BinaryTreeNode<Decision> getTree() {
        return root;
    }

    public void setTree(BinaryTreeNode<Decision> root) {
        this.root = root;
    }

    public Decision traverse(BinaryTreeNode<Decision> node, double time, Level level) {
        if (node == null) return null;

        if (node.getLeft() == null && node.getRight() == null) return node.getValue();

        if (node.getValue() == null) return null;

        if (node.getValue().decide(time, level)) {
            if (node.getRight() != null) {
                return traverse(node.getRight(), time, level);
            }
            else {
                return null;
            }
        }
        else {
            if (node.getLeft() != null) {
                return traverse(node.getLeft(), time, level);
            }
            else {
                return null;
            }
        }
    }

    public void traverse(double time, Level level) {
        Decision decision = traverse(root, time, level);
        if (decision != null) {
            decision.doAction(time, level);
        }
    }
}
