import java.util.Scanner;

public class Loops {
    static public void main(String[] args) {

        // FOR LOOP

        // for (int i = 1; i <= 100; i++) {
        // System.out.println(i + ") Hello World!");
        // }

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Number");
        int num = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " X " + i + " = " + (num * i));
        }

        // FOR LOOP END.

        // WHILE LOOP

        // int i = 1;
        // while (i <= 5) {
        // System.out.println("Hello World!");
        // i++;
        // }

        // WHILE LOOP END.

        // DO WHILE LOOP

        // int j = 1;
        // do {
        // System.out.println(j + ") Hello World!");
        // j++;
        // } while (j <= 5);

        // DO WHILE LOOP END.

    }
}
