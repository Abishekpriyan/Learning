/*
         Multiple Inheritance

    interface B interface C interface D

        \           |           /
         \          |          /
          \         |         /
           \        |        /
            \       |       /

           class InterfaceDemo

 We can also extends keyword and implement keyword in a same program.
 but we have to use extends keyword first and then we should use the implements keyword
 */

interface B{
    void show();
    void printB();
}

interface C{
    int age = 24;
    void show();
    void printC();
}

interface D{
    int age = 14;
    void printD();
}

class E {
    void printE(){
        System.out.println("This is the PrintE method from the Class E");
    }
}
class InterfaceDemo extends E implements B,C,D{

    @Override
    public void show() {
        System.out.println("This is the show method from interface B");
    }
    @Override
    public void printC() {
        System.out.println("This is Printc Method from interface C ");
    }
    @Override
    public void printB() {
        System.out.println("This is PrintB Method from interface B");
    }
    @Override
    public void printD() {
        System.out.println("This is PrintD Method from interface D");
    }
}
public class MultipleInheritanceDemo {
    public static void main(String[] args) {
        InterfaceDemo obj = new InterfaceDemo();
        obj.show();
        obj.printB();
        obj.printC();
        obj.printD();
        System.out.println("C Age is " + C.age + "    " + "D Age is " + D.age);
        obj.printE();
    }
}
