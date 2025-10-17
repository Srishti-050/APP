import java.util.ArrayList;
import java.util.Scanner;

public class BankManagementSystem {

    static class BankAccount {
        private int accountNumber;
        private String accountHolderName;
        private double balance;

        // Constructor
        public BankAccount(int accountNumber, String accountHolderName, double balance) {
            this.accountNumber = accountNumber;
            this.accountHolderName = accountHolderName;
            this.balance = balance;
        }

        // Getter for account number
        public int getAccountNumber() {
            return accountNumber;
        }

        // Deposit method (method overloading)
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposited: " + amount + ". New Balance: " + balance);
            } else {
                System.out.println("Deposit amount must be positive.");
            }
        }

        // Withdraw method
        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawn: " + amount + ". New Balance: " + balance);
            } else {
                System.out.println("Insufficient balance or invalid amount.");
            }
        }

        // Transfer method
        public void transfer(BankAccount target, double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                target.balance += amount;
                System.out.println("Transferred " + amount + " to " + target.accountHolderName);
                System.out.println("Your New Balance: " + balance);
            } else {
                System.out.println("Transfer failed. Insufficient balance or invalid amount.");
            }
        }

        // Display account info
        public void display() {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account Holder: " + accountHolderName);
            System.out.println("Balance: " + balance);
            System.out.println("---------------------------");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<BankAccount> accounts = new ArrayList<>();

        // Create two accounts
        BankAccount acc1 = new BankAccount(101, "Aarav", 5000);
        BankAccount acc2 = new BankAccount(102, "Srishti", 3000);

        accounts.add(acc1);
        accounts.add(acc2);

        // Display initial info
        System.out.println("Initial Account Details:");
        for (BankAccount acc : accounts) {
            acc.display();
        }

        // Demo operations
        acc1.deposit(1000);          // Deposit
        acc2.withdraw(500);          // Withdraw
        acc1.transfer(acc2, 2000);   // Transfer

        // Display final info
        System.out.println("Final Account Details:");
        for (BankAccount acc : accounts) {
            acc.display();
        }

        sc.close();
    }
}
