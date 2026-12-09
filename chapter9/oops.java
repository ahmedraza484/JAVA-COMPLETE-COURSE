package chapter9;

public class oops {

    public static void main(String[] args) {
        Students students = new Students(0, "Ahmed");

        students.sum(4, 10);

        System.out.println(students.id);
        System.out.println(students.fullName);
    }
}

class Students {
    public String fullName = "Ahmed";

    void sum(int a, int b) {
        int sum = a + b;
        System.out.println(sum);
    }

    int id;
    String name;

    Students(int id, String name) {
        this.id = id;
        this.name = name;
        System.out.println("This is constructor");
    }
}