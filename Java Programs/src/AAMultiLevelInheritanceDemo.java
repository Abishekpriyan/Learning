/*
--> Multi Level Inheritance
*/

class GrandParent1{
    int a;
    void display(){
        System.out.println("GrandParent");
    }
}

class Parent1 extends GrandParent1{
    int b;
    void print(){
        System.out.println("Parent");
    }
}

class Child1 extends Parent1{
    int c;
    void show(){
        System.out.println("Child");
    }
}

public class AAMultiLevelInheritanceDemo {
    public static void main(String[] args) {
        Child1 obj = new Child1();
        obj.display();
        obj.print();
        obj.show();
        obj.a = 20;
        obj.b = 43;
        obj.c = 18;
        System.out.print(obj.a+obj.b+obj.c);

    }
}