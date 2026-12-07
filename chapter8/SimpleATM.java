import java.util.Scanner;

/**
 * SimpleATM
 */
public class SimpleATM {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = 44.5;
        int choice;
        System.out.println("Welcome to Simple ATM");

        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Current balance: " + balance);
                break;
            case 2:
                System.out.println("Enter your amount: ");
                double amount = scanner.nextDouble();
                if (amount > 0) {
                    balance += amount;
                    System.out.println("New balance: " + balance);
                } else {
                    System.out.println("Amount must be greater than 0.");
                }
                break;
            case 3:
                System.out.println("Enter amount you want to withdraw: ");
                double withdrawAmount = scanner.nextDouble();
                if (withdrawAmount <= 0) {
                    System.out.println("Amount must be greater than 0.");
                } else if (withdrawAmount > balance) {
                    System.out.println("Insufficient balance!");
                } else {
                    balance -= withdrawAmount;
                    System.out.println("Remaining balance: " + balance);
                }
                break;
            case 4:
                System.out.println("Thank you for using ATM. See You Soon!");
            default:
                System.out.println("Invalid choice.");
                break;
        }

    }

}