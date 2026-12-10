package chapter12;

public class ExceptionHandling {
    public static void main(String[] args) {

        int a[] = new int[7];
        System.out.println("Hello Guys");

        try {
            System.out.println(a[8]);
        } catch (Exception e) {
            System.out.println(e);
        } finally{
            System.out.println("I will run always!");
        }
        System.out.println("Bye Guys");
    }
}
