import java.util.*;

public class Account {

    String name;
    long accNumber;
    String accType;
    double balance = 0;
    double minBalance = 500;
    double interestRate = 5;

    String[] transactions = new String[100];
    int tIndex = 0;

    public Account(String name, long accNumber, String accType) {
        this.name = name;
        this.accNumber = accNumber;
        this.accType = accType;
    }

    public void deposit(double amt) {
        if (amt <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        balance += amt;
        transactions[tIndex++] = "Deposited: " + amt;
        System.out.println("Deposit successful.");
    }

    public void withdraw(double amt) {
        if (amt <= 0 || amt > balance || balance - amt < minBalance) {
            System.out.println("Withdrawal not allowed.");
            return;
        }
        balance -= amt;
        transactions[tIndex++] = "Withdrawn: " + amt;
        System.out.println("Withdrawal successful.");
    }

    public void checkBalance() {
        System.out.println("Balance: " + balance);
    }

    public void addInterest() {
        double interest = balance * interestRate / 12 / 100;
        balance += interest;
        transactions[tIndex++] = "Interest: " + interest;
        System.out.println("Interest credited.");
    }

    public void showStatement() {
        if (tIndex == 0) {
            System.out.println("No transactions.");
            return;
        }
        for (int i = 0; i < tIndex; i++) {
            System.out.println((i + 1) + ". " + transactions[i]);
        }
    }

    public void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Account No: " + accNumber);
        System.out.println("Type: " + accType);
        System.out.println("Balance: " + balance);
    }
}