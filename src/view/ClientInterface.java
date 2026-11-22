package view;

import exceptions.AccountException;
import exceptions.InvalidAmountException;
import exceptions.InvalidUserIdException;
import model.BankAccount;
import model.BankApp;
import model.CheckingAccount;

import java.util.List;
import java.util.Scanner;

public class ClientInterface {
    private final BankApp bankApp;
    private final Scanner scanner;

    private final List<String> options = List.of(
            "1 - Create account",
            "2 - Delete account",
            "3 - Make account deposit",
            "4 - Make account withdrawal",
            "5 - Print account info",
            "6 - Exit"
    );

    public ClientInterface() {
        this(new BankApp(), new Scanner(System.in));
    }

    public ClientInterface(BankApp bankApp, Scanner scanner) {
        this.bankApp = bankApp;
        this.scanner = scanner;
    }

    public void start() {
        while (true) {
            printMainMenu();
            String option = scanner.nextLine().trim();

            try {
                switch (option) {
                    case "1" -> addNewAccount();
                    case "2" -> deleteAccount();
                    case "3" -> deposit();
                    case "4" -> withdraw();
                    case "5" -> printInfo();
                    case "6" -> {
                        return;
                    }
                    default -> System.err.println("Error: Please enter a valid choice (1 through 6)\n");
                }
            } catch (AccountException exception) {
                System.err.println("Error: " + exception.getMessage() + "\n");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n****************");
        System.out.println("Banking system: ");
        System.out.println("****************");
        options.forEach(System.out::println);
        System.out.print("\n>>> Choose your option: ");
    }

    private void addNewAccount() {
        printOperationHeader("Creating new account: ");

        System.out.print(">>> Enter customer name: ");
        String name = scanner.nextLine().trim();
        System.out.print(">>> Enter user id: ");
        Long userId = readUserId();
        System.out.print(">>> Enter user password: ");
        String password = scanner.nextLine();
        System.out.print(">>> Confirm password: ");
        String confirmPassword = scanner.nextLine();

        CheckingAccount account = bankApp.createNewAccount(name, userId, password, confirmPassword);
        System.out.println("Account created successfully. Account number: " + account.getAccountNumber());
    }

    private void deleteAccount() {
        printOperationHeader("Deleting account: ");

        System.out.print(">>> Enter user id: ");
        Long userId = readUserId();
        System.out.print(">>> Enter user password: ");
        String password = scanner.nextLine();

        bankApp.deleteAccount(userId, password);
        System.out.println("Account deleted successfully.");
    }

    private void deposit() {
        printOperationHeader("Making a deposit: ");

        System.out.print(">>> Enter user id: ");
        Long userId = readUserId();
        System.out.print(">>> Enter user password: ");
        String password = scanner.nextLine();
        System.out.print(">>> Enter amount: ");
        double amount = readAmount();

        bankApp.deposit(userId, password, amount);
        System.out.println("Deposit completed successfully.");
    }

    private void withdraw() {
        printOperationHeader("Making a withdrawal: ");

        System.out.print(">>> Enter user id: ");
        Long userId = readUserId();
        System.out.print(">>> Enter user password: ");
        String password = scanner.nextLine();
        System.out.print(">>> Enter amount: ");
        double amount = readAmount();

        bankApp.withdraw(userId, password, amount);
        System.out.println("Withdrawal completed successfully.");
    }

    private void printInfo() {
        printOperationHeader("Printing account info: ");

        System.out.print(">>> Enter user id: ");
        Long userId = readUserId();
        System.out.print(">>> Enter user password: ");
        String password = scanner.nextLine();

        BankAccount account = bankApp.authenticate(userId, password);

        System.out.println("\nAccount info: ");
        System.out.println(" - account number: " + account.getAccountNumber());
        System.out.println(" - customer name: " + account.getCustomerName());
        System.out.println(" - account balance: " + account.getAccountBalance());
        System.out.println(" - account type: " + account.getClass().getSimpleName());
        if (account instanceof CheckingAccount checkingAccount) {
            System.out.println(" - account daily withdrawal limit: "
                    + checkingAccount.getDailyWithdrawalLimit());
        }
    }

    private Long readUserId() {
        String value = scanner.nextLine().trim();
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException exception) {
            throw new InvalidUserIdException("User ID must be a number");
        }
    }

    private double readAmount() {
        String value = scanner.nextLine().trim();
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException exception) {
            throw new InvalidAmountException("Amount must be a number");
        }
    }

    private void printOperationHeader(String title) {
        System.out.println("\n****************");
        System.out.println(title);
        System.out.println("****************");
    }
}
