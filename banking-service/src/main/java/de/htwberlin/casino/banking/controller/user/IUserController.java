package de.htwberlin.casino.banking.controller.user;

import de.htwberlin.casino.banking.controller.user.request.RUserRequest;
import de.htwberlin.casino.banking.controller.user.view.RBalanceView;
import de.htwberlin.casino.banking.controller.user.view.RUserView;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/casino/bank/api")
public interface IUserController {
    @GetMapping("/users")
    ResponseEntity<List<RUserView>> listUsers();

    @GetMapping("/user/{id}")
    ResponseEntity<RUserView> getUser(@Positive @PathVariable Long id);

    @PutMapping("/user/{id}")
    ResponseEntity<RUserView> updateUser(
            @Positive @PathVariable Long id,
            @Valid @RequestBody RUserRequest request);

    @DeleteMapping("/user/{id}")
    ResponseEntity<RUserView> deleteUser(@Positive @PathVariable Long id);

    @PostMapping("user")
    ResponseEntity<RUserView> createUser(@Valid @RequestBody RUserRequest request);

    @GetMapping("user/{id}/balance")
    ResponseEntity<RBalanceView> getBalance(@Positive @PathVariable Long id);
}