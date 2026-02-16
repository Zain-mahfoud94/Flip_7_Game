package com.zcompany.Game;


import com.zcompany.CardDealer.Dealer;
import com.zcompany.Player.Player;

import java.util.ArrayList;
import java.util.List;

//Game Engine manages the overall game flow and win conditions
public class GameEngine {
    private final Dealer dealer;
    private final int winningScore;
    private boolean gameOver;

    public GameEngine(Dealer dealer, int winningScore) {
        this.dealer = dealer;
        this.winningScore = winningScore;
        this.gameOver = false;
    }

    //Starts and runs the game until completion
    public void runGame() {
        System.out.println("========================================");
        System.out.println("       FLIP 7 GAME STARTING");
        System.out.println("========================================");
        System.out.println("Players: " + dealer.getPlayers().size());
        System.out.println("Winning Score: " + winningScore);
        System.out.println("========================================\n");

        int roundNumber = 0;

        while (!gameOver) {
            roundNumber++;
            System.out.println("\n════════════════════════════════════");
            System.out.println("║          ROUND " + roundNumber + "                   ║");
            System.out.println("════════════════════════════════════");

            dealer.playRound();

            checkWinCondition();

            if (!gameOver) {
                displayStandings();
            }
        }

        announceWinner();
    }

    //Checks if any player has reached the winning score
    private void checkWinCondition() {
        Player leader = dealer.getCurrentLeader();
        if (leader != null && leader.getTotalScore() >= winningScore) {
            gameOver = true;
        }
    }

    // Displays current standings
    private void displayStandings() {
        System.out.println("\n=== Current Standings ===");
        List<Player> sortedPlayers = new ArrayList<>(dealer.getPlayers());
        sortedPlayers.sort((p1, p2) -> Integer.compare(p2.getTotalScore(), p1.getTotalScore()));

        int rank = 1;
        for (Player player : sortedPlayers) {
            System.out.println(rank + ". " + player.getName() + ": " + player.getTotalScore() + " points");
            rank++;
        }
    }

    // Announces the winner
    private void announceWinner() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║          GAME OVER!                ║");
        System.out.println("╔════════════════════════════════════╗\n");

        Player winner = dealer.getCurrentLeader();
        if (winner != null) {
            System.out.println("🎉 WINNER: " + winner.getName() + " 🎉");
            System.out.println("Final Score: " + winner.getTotalScore() + " points");
            System.out.println();
        }

        displayStandings();

        System.out.println("\n========================================");
        System.out.println("       Thanks for playing FLIP 7!");
        System.out.println("========================================");
    }
}

