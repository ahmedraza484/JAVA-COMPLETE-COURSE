package chapter10;

class Student {
    String name;
    static String university = "NED University";

    Student(String name) {
        this.name = name;
    }

    void display() {
        System.out.println(name + " studies at " + university);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Ali");
        Student s2 = new Student("Sara");

        s1.display();
        s2.display();
        final int age = 23;

        System.out.println(age);
    }
}
