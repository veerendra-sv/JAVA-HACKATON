import java.util.*;

public class BankService {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Account> accounts = new ArrayList<>();

    public static void createAccount() {
        System.out.print("Enter name: ");
        String name = sc.next();

        System.out.print("Enter account number: ");
        long accNo = sc.nextLong();

        System.out.print("Enter account type: ");
        String type = sc.next();

        accounts.add(new Account(name, accNo, type));
        System.out.println("Account created!");
    }

    public static void selectAccount() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        for (int i = 0; i < accounts.size(); i++) {
            System.out.println((i + 1) + ". " + accounts.get(i).name);
        }

        System.out.print("Select account: ");
        int index = sc.nextInt() - 1;

        if (index < 0 || index >= accounts.size()) {
            System.out.println("Invalid choice.");
            return;
        }

        Account acc = accounts.get(index);

        while (true) {
            System.out.println("\n1.Deposit 2.Withdraw 3.Balance 4.Interest 5.Statement 6.Details 7.Back");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> acc.deposit(sc.nextDouble());
                case 2 -> acc.withdraw(sc.nextDouble());
                case 3 -> acc.checkBalance();
                case 4 -> acc.addInterest();
                case 5 -> acc.showStatement();
                case 6 -> acc.showDetails();
                case 7 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
