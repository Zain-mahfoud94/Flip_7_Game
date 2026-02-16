package com.zcompany.Cards;

public class NumberCards implements Card {

    // The value of the card
    private final int value;

    // initialize the card
    public NumberCards(int value) {
        if(value < 0  || value > 12) {
            throw new IllegalArgumentException("The value of the card should be between 0 and 12");
        }
        this.value = value;
    }
    // access the card's value
    public int getValue() {
        return value;
    }

    @Override
    public boolean isActionCard() {
        return false;
    }

    @Override
    public String getDisplayName() {
        return "Number[" + value + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof NumberCards other)) return false;
        return this.value == other.value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }

    @Override
    public String toString() {
        return getDisplayName();
    }
}
