package model;

import exceptions.AccountBalanceException;
import exceptions.InvalidAmountException;
import exceptions.InvalidPasswordException;

public class BankAccount {
    private String customerName;
    private Long accountNumber;
    private Long userId;
    private String userPassword;
    private Double accountBalance;

    public BankAccount(String customerName, Long accountNumber, Long userId, String userPassword) {
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.userId = userId;
        setUserPassword(userPassword);
        this.accountBalance = 0.0;
    }

    public BankAccount(String customerName, Long userId, String userPassword) {
        this(customerName, null, userId, userPassword);
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        if (userPassword == null
                || userPassword.length() < 8
                || userPassword.chars().noneMatch(Character::isDigit)) {
            throw new InvalidPasswordException(
                    "Password must contain at least 8 characters and at least one digit"
            );
        }
        this.userPassword = userPassword;
    }

    public Double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(Double accountBalance) {
        if (accountBalance == null || !Double.isFinite(accountBalance) || accountBalance < 0) {
            throw new AccountBalanceException("Account balance can't be negative or non-finite");
        }
        this.accountBalance = accountBalance;
    }

    public void deposit(double amount) {
        validateAmount(amount);
        accountBalance += amount;
    }

    public void withdraw(double amount) {
        validateAmount(amount);
        if (accountBalance < amount) {
            throw new AccountBalanceException("Insufficient funds");
        }
        accountBalance -= amount;
    }

    private void validateAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero and finite");
        }
    }
}
