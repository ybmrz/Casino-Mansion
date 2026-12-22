package de.htwberlin.casino.slots.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

import de.htwberlin.casino.slots.utilities.Result;

import jakarta.persistence.*;

@Entity
@Table(name = "game_rounds")
public class GameRound {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private BigDecimal bet;
    private BigDecimal multiplier;
    private BigDecimal payout;

    @Enumerated(EnumType.STRING)
    private GameState state;

    protected GameRound() {
        // Required by JPA
    }

    private GameRound(Long userId, BigDecimal bet,
            BigDecimal multiplier, GameState state) {

        this.userId = userId;
        this.bet = bet;
        this.multiplier = multiplier;
        this.state = state;

        this.payout = bet.multiply(multiplier)
                .setScale(2, RoundingMode.UNNECESSARY);
    }

    public static Result<GameRound, GameError> create(
            Long userId,
            BigDecimal bet,
            BigDecimal multiplier,
            GameState state) {

        if (userId == null || userId <= 0) {
            return Result.failure(GameError.INVALID_USER_ID);
        }

        if (bet == null || bet.signum() <= 0 || bet.scale() > 2) {
            return Result.failure(GameError.INVALID_BET);
        }

        if (multiplier == null || multiplier.signum() < 0) {
            return Result.failure(GameError.INVALID_MULTIPLIER);
        }

        if (state == null) {
            return Result.failure(GameError.INVALID_STATE);
        }

        if (state == GameState.LOST && multiplier.signum() != 0) {
            return Result.failure(GameError.INVALID_STATE);
        }

        if (state == GameState.WON && multiplier.signum() <= 0) {
            return Result.failure(GameError.INVALID_STATE);
        }

        if (bet.multiply(multiplier).stripTrailingZeros().scale() > 2) {
            return Result.failure(GameError.INVALID_PAYOUT);
        }

        return Result.success(
                new GameRound(userId, bet, multiplier, state));
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public BigDecimal getBet() {
        return bet;
    }

    public BigDecimal getMultiplier() {
        return multiplier;
    }

    public BigDecimal getPayout() {
        return payout;
    }

    public GameState getState() {
        return state;
    }
}