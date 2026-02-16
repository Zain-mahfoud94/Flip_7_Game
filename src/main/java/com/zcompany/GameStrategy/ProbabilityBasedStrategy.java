package com.zcompany.GameStrategy;


import com.zcompany.Game.GameState;
import com.zcompany.Player.PlayerAction;

public class ProbabilityBasedStrategy implements Gamestrategie {
    private final double riskThreshold;

    // creates a probaility based strategy
    public ProbabilityBasedStrategy(double riskThreshold) {
        if(riskThreshold < 0.0 || riskThreshold > 1.0) {
            throw new IllegalArgumentException("Risk threshold must be between 0,0 and 1,0");
        }
        this.riskThreshold = riskThreshold;
    }
    @Override
    public PlayerAction decideAction(GameState gameState) {
        if( gameState.getWinProbability() >= riskThreshold) {
            return PlayerAction.HIT;
        }
        return PlayerAction.STAY;
    }

    @Override
    public String getStrategyName() {
        return "ProbabilityBased(threshold =" + riskThreshold + ")";
    }
}
