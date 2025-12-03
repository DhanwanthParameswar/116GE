package app.gameengine.statistics;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

import app.gameengine.model.datastructures.BinaryTreeNode;
import app.gameengine.model.datastructures.Comparator;
import app.gameengine.model.datastructures.LinkedListNode;
import app.gameengine.model.datastructures.ScoreComparator;

/**
 * A scoreboard for sorting scores of specific games.
 */
public class Scoreboard {

    private static String STATS_DIRECTORY = "data/stats/";
    private static String STATS_POSTFIX = "_stats.csv";

    private String statsPath;
    private BinaryTreeNode<GameStat> root;
    private Comparator<GameStat> comparator;
    private boolean isLoaded = false;

    public Scoreboard(String gameName) {
        this(gameName, new ScoreComparator());
    }

    public Scoreboard(String gameName, Comparator<GameStat> comparator) {
        this.statsPath = STATS_DIRECTORY + gameName.toLowerCase() + STATS_POSTFIX;
        this.comparator = comparator;
    }

    public Comparator<GameStat> getComparator() {
        return comparator;
    }

    public void setComparator(Comparator<GameStat> comparator) {
        this.comparator = comparator;
    }

    public BinaryTreeNode<GameStat> getScoreTree() {
        return root;
    }

    public void setScoreTree(BinaryTreeNode<GameStat> root) {
        this.root = root;
    }

    public void addScore(GameStat score) {
        root = addScoreHelper(root, score);
    }

    private BinaryTreeNode<GameStat> addScoreHelper(BinaryTreeNode<GameStat> node, GameStat score) {
        if (node == null) return new BinaryTreeNode<>(score, null, null);

        if (comparator.compare(score, node.getValue())) {
            node.setLeft(addScoreHelper(node.getLeft(), score));
        } else {
            node.setRight(addScoreHelper(node.getRight(), score));
        }
        return node;
    }

    public LinkedListNode<GameStat> getScoreList() {
        return null;
    }

    public void loadStats() {
        if (this.isLoaded) return;
        ArrayList<String> lines = readFile(this.statsPath);
        for (String line:lines) {
            String[] parts = line.split(",");
            if(parts.length == 3) {
                String entryName = parts[0];
                double playTime = Double.parseDouble(parts[1]);
                double score = Double.parseDouble(parts[2]);
                addScore(new GameStat(entryName, playTime, score));
            }
        }
        isLoaded = true;
    }

    private static ArrayList<String> readFile(String filename) {
        try {
            return new ArrayList<>(Files.readAllLines(Paths.get(filename)));
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public void saveStats() {
        this.loadStats();
        if (this.root == null) {
            return;
        }
        System.out.println("** Saving statistics to " + this.statsPath + " **");
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(this.statsPath))) {
            for (LinkedListNode<GameStat> stats = this.getScoreList(); stats != null; stats = stats.getNext()) {
                writer.write(stats.getValue().toString() + "\n");
            }
        } catch (IOException e) {
            System.out.println("** Could not save statistics to " + this.statsPath + " **");
            e.printStackTrace();
        }
    }

    public LinkedListNode<GameStat> getScoreList(BinaryTreeNode<GameStat> node) {
        return null;
    }
}