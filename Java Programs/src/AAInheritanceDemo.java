/*
Accessing the Methods and variables of the Super class by using the object of Sub class.

Super Class (Base class, Parent class)
Sub Class (Derived class, Child class)

Inheritance:
--> Single Inheritance
--> Multi Level Inheritance
--> Hierarchical Inheritance
--> Hybrid Inheritance
--> Multiple Inheritance (Can be achieved using Interfaces)
*/

// --> Single Inheritance


class Parent{
    int a;
    void print(){
        System.out.println("Parent");
    }
}

class Child extends Parent{
    int b;
    void show(){
        System.out.println("Child");
    }
}

public class AAInheritanceDemo {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.print();
        obj.show();
        obj.a = 20;
        obj.b = 43;
        System.out.print(obj.a+obj.b);
    }
}