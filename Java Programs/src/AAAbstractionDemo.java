/*
Abstraction method (Abstract)
    --> Abstract method (method having only declaration).
    --> Definition will be written in the derived Class.
    --> Abstract Class (Contains atleast one abstract method).
    --> Concrete Class (Which doesn't contains any abstract methods).
    --> We cannot create object for abstract class.
 */

abstract class AbstractClass {
    abstract void show();
    abstract void print();
    void see(){
        System.out.println("This is a concrete method");
    }
    void see1(){
        System.out.println("Hello");
    }
}

class DClass extends AbstractClass{
    @Override
    void show(){
        System.out.println("This is a Show Method which is derived from abstract class");
    }
    void see1()
    {
        System.out.println("This is a Concreate method which is Overriden from Derived class");
    }

    @Override
    void print() {
        System.out.println("This is a Print Method which is derived from abstract class");
    }
}

public class AAAbstractionDemo {
    public static void main(String[] args) {
        DClass obj = new DClass();
        obj.print();
        obj.show();
        obj.see();
        obj.see1();
    }
}
