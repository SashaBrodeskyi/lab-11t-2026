package model;

import exceptions.AccountBalanceException;
import exceptions.AccountNotFoundException;
import exceptions.AuthenticationException;
import exceptions.DuplicateUserIdException;
import exceptions.InvalidUserIdException;
import exceptions.PasswordMismatchException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class BankApp {
    private final List<BankAccount> accounts = new ArrayList<>();
    private long nextAccountNumber = 1;

    public CheckingAccount createNewAccount(
            String customerName,
            Long userId,
            String password,
            String repeatedPassword
    ) {
        validateUserId(userId);
        if (accounts.stream().anyMatch(account -> Objects.equals(account.getUserId(), userId))) {
            throw new DuplicateUserIdException("Account with this user ID already exists");
        }
        if (!Objects.equals(password, repeatedPassword)) {
            throw new PasswordMismatchException("Passwords don't match");
        }

        CheckingAccount account = new CheckingAccount(
                customerName,
                nextAccountNumber,
                userId,
                password
        );
        accounts.add(account);
        nextAccountNumber++;
        return account;
    }

    public void deleteAccount(Long userId, String password) {
        BankAccount account = authenticate(userId, password);
        if (Double.compare(account.getAccountBalance(), 0.0) != 0) {
            throw new AccountBalanceException("An account with a non-zero balance can't be deleted");
        }
        accounts.remove(account);
    }

    public void deposit(Long userId, String password, double amount) {
        authenticate(userId, password).deposit(amount);
    }

    public void withdraw(Long userId, String password, double amount) {
        authenticate(userId, password).withdraw(amount);
    }

    public BankAccount authenticate(Long userId, String password) {
        BankAccount account = findAccount(userId);
        if (!Objects.equals(account.getUserPassword(), password)) {
            throw new AuthenticationException("Incorrect password");
        }
        return account;
    }

    public List<BankAccount> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    private BankAccount findAccount(Long userId) {
        validateUserId(userId);
        return accounts.stream()
                .filter(account -> Objects.equals(account.getUserId(), userId))
                .findFirst()
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
    }

    private void validateUserId(Long userId) {
        if (userId == null) {
            throw new InvalidUserIdException("User ID must be a number");
        }
    }
}
