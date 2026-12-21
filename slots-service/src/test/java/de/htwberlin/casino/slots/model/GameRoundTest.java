package de.htwberlin.casino.slots.model;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class GameRoundTest {

    @ParameterizedTest
    @ValueSource(strings = { "-10.00", "0.00", "10.001" })
    void constructor_rejectsInvalidBet(String bet) {

        assertThrows(IllegalArgumentException.class, () -> {
            new GameRound(
                    1L,
                    new BigDecimal(bet),
                    BigDecimal.ZERO,
                    GameState.LOST);
        });
    }

    @Test
    void constructor_acceptsValidBet() {

        assertDoesNotThrow(() -> {
            new GameRound(
                    1L,
                    new BigDecimal("10.00"),
                    BigDecimal.ZERO,
                    GameState.LOST);
        });
    }

    @ParameterizedTest
    @ValueSource(longs = { 0L, -1L })
    void constructor_rejectsInvalidUserId(long userId) {
        assertThrows(IllegalArgumentException.class, () -> {
            new GameRound(
                    userId,
                    new BigDecimal("10.00"),
                    BigDecimal.ZERO,
                    GameState.LOST);
        });
    }

    @Test
    void constructor_rejectsNullUserId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new GameRound(
                    null,
                    new BigDecimal("10.00"),
                    BigDecimal.ZERO,
                    GameState.LOST);
        });
    }

    @Test
    void constructor_rejectsNegativeMultiplier() {
        assertThrows(IllegalArgumentException.class, () -> {
            new GameRound(
                    1L,
                    new BigDecimal("10.00"),
                    new BigDecimal("-1.00"),
                    GameState.LOST);
        });
    }

    @Test
    void constructor_rejectsNullMultiplier() {
        assertThrows(IllegalArgumentException.class, () -> {
            new GameRound(
                    1L,
                    new BigDecimal("10.00"),
                    null,
                    GameState.LOST);
        });
    }

    @Test
    void constructor_rejectsNullState() {
        assertThrows(IllegalArgumentException.class, () -> {
            new GameRound(
                    1L,
                    new BigDecimal("10.00"),
                    BigDecimal.ZERO,
                    null);
        });
    }

    @Test
    void constructor_rejectsLostRoundWithPositiveMultiplier() {
        assertThrows(IllegalArgumentException.class, () -> {
            new GameRound(
                    1L,
                    new BigDecimal("10.00"),
                    new BigDecimal("1.99"),
                    GameState.LOST);
        });
    }

    @Test
    void constructor_rejectsWonRoundWithZeroMultiplier() {
        assertThrows(IllegalArgumentException.class, () -> {
            new GameRound(
                    1L,
                    new BigDecimal("10.00"),
                    BigDecimal.ZERO,
                    GameState.WON);
        });
    }

    @Test
    void constructor_calculatesWinningPayout() {

        GameRound game = new GameRound(
                1L,
                new BigDecimal("10.00"),
                new BigDecimal("1.99"),
                GameState.WON);

        assertEquals(
                0,
                new BigDecimal("19.90").compareTo(game.getPayout()));
    }

    @Test
    void constructor_calculatesLosingPayout() {

        GameRound game = new GameRound(
                1L,
                new BigDecimal("10.00"),
                BigDecimal.ZERO,
                GameState.LOST);

        assertEquals(0, game.getPayout().signum());
    }

    @Test
    void constructor_rejectsNullBet() {
        assertThrows(IllegalArgumentException.class, () -> {
            new GameRound(
                    1L,
                    null,
                    BigDecimal.ZERO,
                    GameState.LOST);
        });
    }

    @Test
    void constructor_calculatesPayoutWithTwoDecimalPlaces() {

        GameRound game = new GameRound(
                1L,
                new BigDecimal("10.00"),
                new BigDecimal("2.00"),
                GameState.WON);

        assertEquals(
                new BigDecimal("20.00"),
                game.getPayout());
    }

    @Test
    void constructor_rejectsPayoutWithFractionalCent() {

        assertThrows(ArithmeticException.class, () -> {
            new GameRound(
                    1L,
                    new BigDecimal("0.01"),
                    new BigDecimal("1.99"),
                    GameState.WON);
        });
    }
}