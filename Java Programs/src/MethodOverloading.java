/* Polymorphism in Java — Definition
   Polymorphism means one name, many forms.
   In Java, the same method can behave differently depending on the object or arguments.
   👉 In simple words: Same method, different outputs.

   1. Compile‑time Polymorphism (Method Overloading)
        Same method name, different parameters.*/

class Calculator {
    void add(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }

    void add(double a, double b) {
        System.out.println("Sum: " + (a + b));
    }
}

public class MethodOverloading {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.add(5, 10);       // calls int version
        c.add(2.5, 3.5);    // calls double version
    }
}