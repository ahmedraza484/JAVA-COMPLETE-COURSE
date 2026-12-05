package chapter05;

import java.util.Scanner;

public class Methods {
    static void printMyName() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Your Name");
        String name = scanner.next();
        System.out.println("Your Entered Name Is : " + name);
    }

    // static void sum() {
    // Scanner scanner = new Scanner(System.in);
    // System.out.println("Enter first number");
    // int a = scanner.nextInt();
    // System.out.println("Enter second number");
    // int b = scanner.nextInt();
    // int sum = a + b;
    // System.out.println(sum);
    // }

    static int calculateSum(int a, int b) {
        int sum = a + b;
        return sum;
    }

    static int mulply(int a,int b){
        int multiply = a * b;
        return  multiply;
    }

    static void main(String[] args) {
        printMyName();
        int sum = calculateSum(4, 5);
        System.out.println(sum);
        System.out.println(mulply(4, 5));
    }

}
