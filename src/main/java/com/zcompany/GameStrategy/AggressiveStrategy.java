package com.zcompany.GameStrategy;


import com.zcompany.Game.GameState;
import com.zcompany.Player.PlayerAction;

public class AggressiveStrategy implements Gamestrategie {
    @Override
    public PlayerAction decideAction(GameState gameState) {
        if(gameState.getWinProbability() > 0.3) {
            return PlayerAction.HIT;
        }
        return PlayerAction.STAY;
    }

    @Override
    public String getStrategyName() {
        return "Aggressive";
    }
}
