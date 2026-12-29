/* Inheritance is an OOP concept where one class (child/subclass) acquires the properties and
   behaviors (fields and methods) of another class (parent/superclass).
   It allows code reusability and supports polymorphism.
   In simple words: Child class gets features of Parent class.

   Single Inheritance
      One parent → one child. */

class Animals {
    void eat() {
        System.out.println("Animal eats");
    }
}

class Dogs extends Animals {
    void bark() {
        System.out.println("Dog barks");
    }
}

public class SingleInheritanceDemo {
    public static void main(String[] args) {
        Dogs d = new Dogs();
        d.eat();   // inherited
        d.bark();  // own method
    }
}
