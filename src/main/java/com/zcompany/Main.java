package com.zcompany;


import com.zcompany.CardDealer.Dealer;
import com.zcompany.Game.GameEngine;
import com.zcompany.GameStrategy.AggressiveStrategy;
import com.zcompany.GameStrategy.ConservativeStrategy;
import com.zcompany.GameStrategy.Gamestrategie;
import com.zcompany.GameStrategy.ProbabilityBasedStrategy;
import com.zcompany.Player.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Create players
        List<Player> players = new ArrayList<>();
        players.add(new Player(1, "Alice"));
        players.add(new Player(2, "Bob"));
        players.add(new Player(3, "Charlie"));
        players.add(new Player(4, "Diana"));

        // Assign strategies to players
        Map<Player, Gamestrategie> strategies = new HashMap<>();
        strategies.put(players.get(0), new ProbabilityBasedStrategy(0.5));  // Balanced
        strategies.put(players.get(1), new ConservativeStrategy(25));         // Conservative
        strategies.put(players.get(2), new AggressiveStrategy());             // Aggressive
        strategies.put(players.get(3), new ProbabilityBasedStrategy(0.7));  // Cautious

        // Create dealer and game engine
        Dealer dealer = new Dealer(players, strategies);
        GameEngine gameEngine = new GameEngine(dealer, 200);

        // Run the game
        gameEngine.runGame();
    }
}