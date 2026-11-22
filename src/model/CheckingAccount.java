package model;

import exceptions.InvalidAmountException;
import exceptions.WithdrawalLimitExceededException;

public class CheckingAccount extends BankAccount {
    private double dailyWithdrawalLimit = 300.0;

    public CheckingAccount(String customerName, Long accountNumber, Long userId, String userPassword) {
        super(customerName, accountNumber, userId, userPassword);
    }

    public CheckingAccount(String customerName, Long userId, String userPassword) {
        super(customerName, userId, userPassword);
    }

    public double getDailyWithdrawalLimit() {
        return dailyWithdrawalLimit;
    }

    public void setDailyWithdrawalLimit(double dailyWithdrawalLimit) {
        if (!Double.isFinite(dailyWithdrawalLimit) || dailyWithdrawalLimit <= 0) {
            throw new InvalidAmountException("Daily withdrawal limit must be greater than zero and finite");
        }
        this.dailyWithdrawalLimit = dailyWithdrawalLimit;
    }

    @Override
    public void deposit(double amount) {
        super.deposit(amount);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > dailyWithdrawalLimit) {
            throw new WithdrawalLimitExceededException("Withdrawal amount exceeds the daily limit");
        }
        super.withdraw(amount);
    }
}
