import java.util.Scanner;

public class Inputs {
    public void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // CODE FOR ADULT OR NOT
        System.out.println("Enter Your Age to check You are adult or not");
        int age = scanner.nextInt();
        if (age >= 18) {
            System.out.println("You are adult now, Age entered by You is " + age);
        } else {
            System.out.println("You are minor now, Age entered by You is " + age);
        }
        // CODE FOR ADULT OR NOT END.

        // CODE FOR EVEN OR ODD FINDER

        System.out.println("Enter number to check its even or odd");
        int num = scanner.nextInt();

        if (num % 2 == 0) {
            System.out.println("Number is even " + num);
        } else {
            System.out.println("Number is odd " + num);
        }

        // CODE FOR EVEN OR ODD FINDER END.

        // CODE FOR CALCULATOR

        System.out.println("Enter first number");
        int a = scanner.nextInt();
        System.out.println("Enter second number");
        int b = scanner.nextInt();

        System.out.println("Choose a method ( * / + - )");

        String method = scanner.next();

        if (method.equals("*")) {
            int multiple = a * b;
            System.out.println(multiple);
        } else if (method.equals("/")) {
            int divide = a / b;
            System.out.println(divide);
        }
        // CODE FOR CALCULATOR END.

        // CODE FOR PERCENTAGE FINDER
        System.out.println("Enter your obtained numbers");
        int obtainedNum = scanner.nextInt();
        System.out.println("Enter total numbers");
        int totalNum = scanner.nextInt();

        double percentage = ((double) obtainedNum / totalNum) * 100;
        System.out.println(percentage);

        if (percentage >= 90) {
            System.out.println("Grade A+");
        } else if (percentage >= 80) {
            System.out.println("Grade A");
        } else if (percentage >= 70) {
            System.out.println("Grade B");
        } else if (percentage >= 60) {
            System.out.println("Grade C");

        } else if (percentage >= 50) {
            System.out.println("Grade D");
        } else if (percentage <= 40) {
            System.out.println("Taraqi Pass");
        }

        // CODE FOR PERCENTAGE FINDER END.

        // CODE FOR BUTTON CLICKED
        System.out.println("Enter a button Number");
        int button = scanner.nextInt();

        switch (button) {
            case 1:
                System.out.println("Hi");
                break;
            case 2:
                System.out.println("Hello");
                break;
            case 3:
                System.out.println("Good Morning");
                break;
            default:
                System.out.println("Invalid Button");
        }
        // CODE FOR BUTTON CLICKED END.

        
        scanner.close();
    }
}
