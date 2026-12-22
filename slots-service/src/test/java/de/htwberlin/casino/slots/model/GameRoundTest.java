package de.htwberlin.casino.slots.model;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class GameRoundTest {

    @ParameterizedTest
    @ValueSource(strings = { "-10.00", "0.00", "10.001" })
    void create_rejectsInvalidBet(String bet) {

        var result = GameRound.create(
                1L,
                new BigDecimal(bet),
                BigDecimal.ZERO,
                GameState.LOST);

        assertTrue(result.isFailure());
        assertEquals(GameError.INVALID_BET, result.getFailureData());
        assertNull(result.getSuccessData());
    }

    @Test
    void create_acceptsValidBet() {

        var result = GameRound.create(
                1L,
                new BigDecimal("10.00"),
                BigDecimal.ZERO,
                GameState.LOST);

        assertTrue(result.isSuccess());
        assertNotNull(result.getSuccessData());
        assertNull(result.getFailureData());
    }

    @ParameterizedTest
    @ValueSource(longs = { 0L, -1L })
    void create_rejectsInvalidUserId(long userId) {

        var result = GameRound.create(
                userId,
                new BigDecimal("10.00"),
                BigDecimal.ZERO,
                GameState.LOST);

        assertTrue(result.isFailure());
        assertEquals(GameError.INVALID_USER_ID, result.getFailureData());
        assertNull(result.getSuccessData());
    }

    @Test
    void create_rejectsNullUserId() {

        var result = GameRound.create(
                null,
                new BigDecimal("10.00"),
                BigDecimal.ZERO,
                GameState.LOST);

        assertTrue(result.isFailure());
        assertEquals(GameError.INVALID_USER_ID, result.getFailureData());
        assertNull(result.getSuccessData());
    }

    @Test
    void create_rejectsNegativeMultiplier() {

        var result = GameRound.create(
                1L,
                new BigDecimal("10.00"),
                new BigDecimal("-1.00"),
                GameState.LOST);

        assertTrue(result.isFailure());
        assertEquals(GameError.INVALID_MULTIPLIER, result.getFailureData());
        assertNull(result.getSuccessData());
    }

    @Test
    void create_rejectsNullMultiplier() {

        var result = GameRound.create(
                1L,
                new BigDecimal("10.00"),
                null,
                GameState.LOST);

        assertTrue(result.isFailure());
        assertEquals(GameError.INVALID_MULTIPLIER, result.getFailureData());
        assertNull(result.getSuccessData());
    }

    @Test
    void create_rejectsNullState() {

        var result = GameRound.create(
                1L,
                new BigDecimal("10.00"),
                BigDecimal.ZERO,
                null);

        assertTrue(result.isFailure());
        assertEquals(GameError.INVALID_STATE, result.getFailureData());
        assertNull(result.getSuccessData());
    }

    @Test
    void create_rejectsLostRoundWithPositiveMultiplier() {

        var result = GameRound.create(
                1L,
                new BigDecimal("10.00"),
                new BigDecimal("2.00"),
                GameState.LOST);

        assertTrue(result.isFailure());
        assertEquals(GameError.INVALID_STATE, result.getFailureData());
        assertNull(result.getSuccessData());
    }

    @Test
    void create_rejectsWonRoundWithZeroMultiplier() {

        var result = GameRound.create(
                1L,
                new BigDecimal("10.00"),
                BigDecimal.ZERO,
                GameState.WON);

        assertTrue(result.isFailure());
        assertEquals(GameError.INVALID_STATE, result.getFailureData());
        assertNull(result.getSuccessData());
    }

    @Test
    void create_calculatesWinningPayout() {

        var result = GameRound.create(
                1L,
                new BigDecimal("10.00"),
                new BigDecimal("1.99"),
                GameState.WON);

        assertTrue(result.isSuccess());

        GameRound game = result.getSuccessData();

        assertEquals(new BigDecimal("19.90"), game.getPayout());
    }

    @Test
    void create_calculatesLosingPayout() {

        var result = GameRound.create(
                1L,
                new BigDecimal("10.00"),
                BigDecimal.ZERO,
                GameState.LOST);

        assertTrue(result.isSuccess());

        GameRound game = result.getSuccessData();

        assertEquals(new BigDecimal("0.00"), game.getPayout());
    }

    @Test
    void create_rejectsNullBet() {

        var result = GameRound.create(
                1L,
                null,
                BigDecimal.ZERO,
                GameState.LOST);

        assertTrue(result.isFailure());
        assertEquals(GameError.INVALID_BET, result.getFailureData());
        assertNull(result.getSuccessData());
    }

    @Test
    void create_calculatesPayoutWithTwoDecimalPlaces() {

        var result = GameRound.create(
                1L,
                new BigDecimal("10.00"),
                new BigDecimal("2.00"),
                GameState.WON);

        assertTrue(result.isSuccess());

        GameRound game = result.getSuccessData();

        assertEquals(new BigDecimal("20.00"), game.getPayout());
    }

    @Test
    void create_rejectsPayoutWithFractionalCent() {

        var result = GameRound.create(
                1L,
                new BigDecimal("0.01"),
                new BigDecimal("1.99"),
                GameState.WON);

        assertTrue(result.isFailure());
        assertEquals(GameError.INVALID_PAYOUT, result.getFailureData());
        assertNull(result.getSuccessData());
    }

    @Test
    void create_returnsFailureWhenBetIsNegative() {

        var result = GameRound.create(
                1L,
                new BigDecimal("-10.00"),
                new BigDecimal("2.00"),
                GameState.WON);

        assertTrue(result.isFailure());
        assertEquals(GameError.INVALID_BET, result.getFailureData());
        assertNull(result.getSuccessData());
    }
}