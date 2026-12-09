package chapter9.four_pillar_of_oops;

class Animal {

    void sound() {
        System.out.println("Animal Sounds");
    }

    void eat() {
        System.out.println("Eating");
    }

}

class Dog extends Animal {
    void sound() {
        super.sound();
        System.out.println("Dog Barks!");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.sound();
    }
}