package com.zcompany.Player;

// Represents a player in the game
public class Player {
    private final String name;
    private final int id;
    private int totalScore;
    private PlayerHand currentHand;

    public Player(int id, String name) {
        this.id = id;
        this.name = name;
        this.totalScore = 0;
        this.currentHand = new PlayerHand();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public void addToTotalScore(int points) {
        this.totalScore += points;
    }

    public PlayerHand getCurrentHand() {
        return currentHand;
    }

    public void resetHand() {
        this.currentHand = new PlayerHand();
    }

    @Override
    public String toString() {
        return "Player{id=" + id + ", name='" + name + "', totalScore=" + totalScore + "}";
    }
}