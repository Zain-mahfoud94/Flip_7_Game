package com.zcompany.GameStrategy;


import com.zcompany.Cards.Card;
import com.zcompany.Game.GameState;
import com.zcompany.Player.PlayerAction;

public class ConservativeStrategy implements Gamestrategie {
    private final int targetScore;

    //Creates a conservative strategy
    public ConservativeStrategy(int targetScore) {
        this.targetScore = targetScore;
    }

    @Override
    public PlayerAction decideAction(GameState gameState) {
        int currentScore = 0;
        for (Card card : gameState.getPlayerCards()) {
            if (!card.isActionCard()) {
                currentScore += card.getValue();
            }
        }

        // Stop if we've reached our target or if probability is low
        if (currentScore >= targetScore || gameState.getWinProbability() < 0.6) {
            return PlayerAction.STAY;
        }
        return PlayerAction.HIT;
    }

    @Override
    public String getStrategyName() {
        return "Conservative(target=" + targetScore + ")";
    }
}
