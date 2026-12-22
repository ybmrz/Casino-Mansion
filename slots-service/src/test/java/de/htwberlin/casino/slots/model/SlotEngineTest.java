package de.htwberlin.casino.slots.model;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SlotEngineTest {

    @ParameterizedTest
@CsvSource(
    value = {
        "NULL, CHERRY, LEMON",
        "CHERRY, NULL, LEMON",
        "CHERRY, LEMON, NULL",
        "NULL, NULL, NULL"
    },
    nullValues = "NULL"
)
void evaluate_rejectsNullSymbols(
        Symbol first,
        Symbol second,
        Symbol third) {

    SlotEngine engine = new SlotEngine();

    assertThrows(IllegalArgumentException.class,
            () -> engine.evaluate(first, second, third));
}
    @Test
void evaluate_returnsWonWhenFirstAndSecondMatch() {

    SlotEngine engine = new SlotEngine();

    assertEquals(GameState.WON,
            engine.evaluate(
                    Symbol.CHERRY,
                    Symbol.CHERRY,
                    Symbol.LEMON));
}
@Test
void evaluate_returnsWonWhenSecondAndThirdMatch() {

    SlotEngine engine = new SlotEngine();

    assertEquals(GameState.WON,
            engine.evaluate(
                    Symbol.LEMON,
                    Symbol.CHERRY,
                    Symbol.CHERRY));
}
@Test
void evaluate_returnsWonWhenAllSymbolsMatch() {

    SlotEngine engine = new SlotEngine();

    assertEquals(GameState.WON,
            engine.evaluate(
                    Symbol.CHERRY,
                    Symbol.CHERRY,
                    Symbol.CHERRY));
}
@Test
void evaluate_returnsLostWhenAllSymbolsDiffer() {

    SlotEngine engine = new SlotEngine();

    assertEquals(GameState.LOST,
            engine.evaluate(
                    Symbol.CHERRY,
                    Symbol.LEMON,
                    Symbol.DIAMOND));
}
@Test
void evaluate_rejectsNullSymbols() {

    SlotEngine engine = new SlotEngine();

    assertThrows(IllegalArgumentException.class,
            () -> engine.evaluate(
                    null,
                    Symbol.CHERRY,
                    Symbol.LEMON));
}
}