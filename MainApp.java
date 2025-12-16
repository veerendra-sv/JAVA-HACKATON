import java.util.*;

public class MainApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1.Create Account 2.Select Account 3.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> BankService.createAccount();
                case 2 -> BankService.selectAccount();
                case 3 -> {
                    System.out.println("Thank you!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
