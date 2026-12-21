package de.htwberlin.casino.slots.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.math.RoundingMode;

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

    public GameRound(Long userId, BigDecimal bet,
            BigDecimal multiplier, GameState state) {

        if (bet == null || bet.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Bet must be greater than zero");

        }
        if (userId == null || userId <= 0) {
            throw new IllegalArgumentException(
                    "User ID must be positive");
        }
        if (bet.scale() > 2) {
            throw new IllegalArgumentException(
                    "Bet must have at most two decimal places");
        }
        if (multiplier == null || multiplier.signum() < 0) {
            throw new IllegalArgumentException(
                    "Multiplier must not be null or negative");
        }

        if (state == null) {
            throw new IllegalArgumentException(
                    "Game state must not be null");
        }
        if (state == GameState.LOST && multiplier.signum() != 0) {
            throw new IllegalArgumentException(
                    "Lost rounds must have a zero multiplier");
        }

        if (state == GameState.WON && multiplier.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Won rounds must have a positive multiplier");
        }
        this.userId = userId;
        this.bet = bet;
        this.multiplier = multiplier;
        this.state = state;
        this.payout = bet.multiply(multiplier).setScale(2, RoundingMode.UNNECESSARY);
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