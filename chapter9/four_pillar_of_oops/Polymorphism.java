package chapter9.four_pillar_of_oops;

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dogs barks");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat Meoows");
    }
}

public class Polymorphism {
    public static void main(String[] args) {

        Animal animal2 = new Dog();
        Animal animal3 = new Cat();

        animal2.sound();
        animal3.sound();

    }
}
