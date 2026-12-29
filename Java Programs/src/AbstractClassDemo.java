/* An abstract class is a class that cannot be instantiated (you cannot create objects of it)
   and is meant to be inherited by other classes.
   👉 It can contain both abstract methods and normal methods.

    🔧 Abstract Method – Definition (Simple)
    An abstract method is a method without a body (only declaration).
    The subclass must override it and provide the implementation.
    👉 It ends with a semicolon ; and is written inside an abstract class.

    Key Points (Easy to Remember)
       abstract class → cannot create objects
       abstract method → only idea, no body
       subclass must override abstract methods
       abstract class can have normal methods + variables
       used for partial implementation + common structure  */

abstract class Animal4 {        // abstract class
    abstract void sound();     // abstract method (no body)

    void sleep() {             // normal method
        System.out.println("Animal sleeps");
    }

}

class Dog4 extends Animal4 {
    void sound() {             // implementing abstract method
        System.out.println("Dog barks");
    }
}

public class AbstractClassDemo {
    public static void main(String[] args) {
        // Animal a = new Animal(); // ❌ Not allowed (abstract class)

        Dog4 d = new Dog4();
        d.sound();  // Dog's implementation
        d.sleep();  // inherited normal method
    }
}