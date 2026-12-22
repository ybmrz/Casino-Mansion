package de.htwberlin.casino.slots.model;

public class SlotEngine {


    public GameState evaluate(Symbol first,
                              Symbol second,
                              Symbol third) {
                                if (first == null || second == null || third == null) {
    throw new IllegalArgumentException(
            "Symbols must not be null");
}

        if (first == second ||
            first == third ||
            second == third) {

            return GameState.WON;
        }

        return GameState.LOST;
    }
}