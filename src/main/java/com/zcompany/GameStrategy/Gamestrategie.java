package com.zcompany.GameStrategy;


import com.zcompany.Game.GameState;
import com.zcompany.Player.PlayerAction;

//Strategy pattern interface for player decision-making
public interface Gamestrategie {

    // Decides what action to take given the current game state
    PlayerAction decideAction(GameState gameState);

    // Gets the name/description of this strategy
    String getStrategyName();
}
