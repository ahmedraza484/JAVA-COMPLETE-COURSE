package chapter11;

interface Payment {
    void pay(double amount);

}

class UPI implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Pay via UPI");
    }
}

enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

enum Status {
    SUCCESS,
    ERROR,
    PENDING
}

record User(String name, int age) {

}

public class Interfaces {
    public static void main(String[] args) {
        Payment payment = new UPI();
        payment.pay(5);
        Day toDay = Day.FRIDAY;
        System.out.println(toDay);

        Status status = Status.SUCCESS;
        System.out.println(status);

        User user = new User("Ahmed", 23);
        System.out.println(user.name());

    }
}
