import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your first number");
        int a = scanner.nextInt();
        System.out.println("Enter your second number");
        int b = scanner.nextInt();

        System.out.println("Choose method ( * / + - )");
        String method = scanner.next();

        if (method.equals("*")) {
            int multiple = a * b;
            System.out.println(multiple);
        } else if (method.equals("/")) {
            int division = a / b;
            System.out.println(division);
        } else if (method.equals("+")) {
            int addition = a + b;
            System.out.println(addition);
        } else if (method.equals("-")) {
            int subs = a + b;
            System.out.println(subs);
        }
        scanner.close();
    }
}