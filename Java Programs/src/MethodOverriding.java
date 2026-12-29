/* 2. Runtime Polymorphism (Method Overriding)
         Child class provides its own version of a parent class method. */

class Animal3 {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog3 extends Animal3 {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Animal3 a = new Dog3();   // polymorphism
        a.sound();              // calls Dog’s sound()
    }
}