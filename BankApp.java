import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Console banking system: create accounts, deposit, withdraw, transfer and view balances.
 * Compile and run:  javac BankApp.java && java BankApp
 */
public class BankApp {

    static class InsufficientFundsException extends Exception {
        InsufficientFundsException(String message) { super(message); }
    }

    static class Account {
        private final String number;
        private final String owner;
        private double balance;

        Account(String number, String owner, double opening) {
            this.number = number;
            this.owner = owner;
            this.balance = opening;
        }

        void deposit(double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            balance += amount;
        }

        void withdraw(double amount) throws InsufficientFundsException {
            if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            if (amount > balance) throw new InsufficientFundsException("Insufficient funds: balance is " + balance);
            balance -= amount;
        }

        String getNumber() { return number; }
        String getOwner() { return owner; }
        double getBalance() { return balance; }
    }

    static class Bank {
        private final Map<String, Account> accounts = new LinkedHashMap<>();
        private int nextNumber = 1001;

        Account open(String owner, double opening) {
            Account account = new Account(String.valueOf(nextNumber++), owner, opening);
            accounts.put(account.getNumber(), account);
            return account;
        }

        Account find(String number) {
            Account account = accounts.get(number);
            if (account == null) throw new IllegalArgumentException("No account " + number);
            return account;
        }

        void transfer(String from, String to, double amount) throws InsufficientFundsException {
            Account source = find(from), target = find(to);
            source.withdraw(amount);
            target.deposit(amount);
        }

        Iterable<Account> all() { return accounts.values(); }
    }

    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println("\n1) Open account  2) Deposit  3) Withdraw  4) Transfer  5) List accounts  0) Exit");
            System.out.print("Choice: ");
            if (!in.hasNextLine()) break;
            String choice = in.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Owner name: ");
                        String owner = in.nextLine().trim();
                        System.out.print("Opening deposit: ");
                        Account a = bank.open(owner, Double.parseDouble(in.nextLine().trim()));
                        System.out.println("Opened account " + a.getNumber() + " for " + owner);
                    }
                    case "2" -> {
                        System.out.print("Account number: ");
                        Account a = bank.find(in.nextLine().trim());
                        System.out.print("Amount: ");
                        a.deposit(Double.parseDouble(in.nextLine().trim()));
                        System.out.printf("New balance: %.2f%n", a.getBalance());
                    }
                    case "3" -> {
                        System.out.print("Account number: ");
                        Account a = bank.find(in.nextLine().trim());
                        System.out.print("Amount: ");
                        a.withdraw(Double.parseDouble(in.nextLine().trim()));
                        System.out.printf("New balance: %.2f%n", a.getBalance());
                    }
                    case "4" -> {
                        System.out.print("From account: ");
                        String from = in.nextLine().trim();
                        System.out.print("To account: ");
                        String to = in.nextLine().trim();
                        System.out.print("Amount: ");
                        bank.transfer(from, to, Double.parseDouble(in.nextLine().trim()));
                        System.out.println("Transfer complete.");
                    }
                    case "5" -> {
                        for (Account a : bank.all()) {
                            System.out.printf("%s  %-15s %10.2f%n", a.getNumber(), a.getOwner(), a.getBalance());
                        }
                    }
                    case "0" -> {
                        System.out.println("Goodbye.");
                        return;
                    }
                    default -> System.out.println("Unknown choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (IllegalArgumentException | InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
