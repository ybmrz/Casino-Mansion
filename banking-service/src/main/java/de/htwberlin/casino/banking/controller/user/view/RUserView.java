package de.htwberlin.casino.banking.controller.user.view;

import de.htwberlin.casino.banking.model.user.User;

import java.util.Objects;

public record RUserView(Long userId, String firstName, String lastName) {

    public static RUserView of(User user) {
        Objects.requireNonNull(user, "user must not be null");
        return new RUserView(user.getId(), user.getFirstName(), user.getLastName());
    }
}
