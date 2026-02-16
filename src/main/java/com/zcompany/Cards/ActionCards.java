package com.zcompany.Cards;

public enum ActionCards implements Card {
    FREEZE("Freeze"),
    FLIP_THREE("Flip Three"),
    SECOND_CHANCE("Second Chance");

    private final String displayName;

    ActionCards(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public int getValue() {
        return -1; // action cards don't have any value
    }

    @Override
    public boolean isActionCard() {
        return true;
    }

    @Override
    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return getDisplayName();
    }
}
