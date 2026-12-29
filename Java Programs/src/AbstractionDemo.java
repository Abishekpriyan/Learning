/* Abstraction focuses on exposing essential features while hiding implementation details,
   often using abstract classes or interfaces. You define what should be done,
   and concrete classes define how it’s done. */

abstract class Animal {
    abstract void sound(); // only the idea (no details)
    abstract void color(); // only the idea (no details)
}

class Dog extends Animal {
    void sound() {             // actual implementation
        System.out.println("Bark");
    }
    void color() {             // actual implementation
        System.out.println("Golden");
    }
}

public class AbstractionDemo {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();// prints "Bark"
        a.color();// prints "Golden"
    }
}