package com.zcompany.Cards;

public interface Card {

    // return the base point value
    int getValue();

    //return true if action card, false otherwise
    boolean isActionCard();

    // return string representation of the card
    String getDisplayName();
}
