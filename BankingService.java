import java.util.Scanner;

// User-defined exception
class InvalidChoiceException extends Exception {
    public InvalidChoiceException(String msg) {
        super(msg);
    }
}

public class BankingService {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            if (choice != 1 && choice != 2) {
                throw new InvalidChoiceException("Input number not present in menu.");
            }

            System.out.println("Valid option selected.");

        } catch (InvalidChoiceException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}