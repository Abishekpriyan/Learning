/*  An interface is a fully abstract blueprint in Java that contains abstract methods (without body) and constants.
    A class uses the implements keyword to inherit an interface and provide the method implementations.
    👉 In simple words: Interface tells WHAT to do; class tells HOW to do it.

    📝 Key Points (Easy to Remember)
        Interface contains abstract methods (and from Java 8: default + static methods).
        A class must implement all abstract methods.
        A class can implement multiple interfaces → solves multiple inheritance.
        Variables in an interface are public, static, and final by default.
        Methods are public and abstract by default.  */

interface Father{
    abstract void gender();
    static void call(){
        System.out.println("calling");
    }
}

interface Mother{
    abstract void gender();
    static void call(){
        System.out.println("Calling 1");
    }
}

class Son implements Father,Mother{
    public void gender(){
        System.out.println("M");
    }
    public void tell(){
        System.out.println("Telling");
    }

}

public class InterfaceClassDemo {
    public static void main(String[] args) {
        Son s = new Son();
        s.gender();
        s.tell();
        Father.call();
        Mother.call();
   }
}