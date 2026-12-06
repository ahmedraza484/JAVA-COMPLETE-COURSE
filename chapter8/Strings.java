package chapter8;

public class Strings {
    public static void main(String args[]) {

        // STRING DECLARATION

        String name = "Tony";
        System.out.println(name);

        // STRING DECLARATION END.

        // CONCATENATION

        String firstName = "Tony";
        String lastName = "Stark";
        String fullName = firstName + " " + lastName;
        System.out.println(fullName);
        // CONCATENATION END

        // LENGTH
        System.out.println(fullName.length());
        // LENGTH END.

        // CHAR AT

        for (int i = 0; i <= fullName.length(); i++) {
            // System.out.println(fullName.charAt(i));
        }

        // CHAR ART END

        // COMPARE

        String name1 = "Tony";
        String name2 = "Tony";

        if (name1.compareTo(name2) == 0) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }
        

    }
}
