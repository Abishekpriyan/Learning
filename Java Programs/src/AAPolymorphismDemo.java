/*
Polymorphism (Same thing in different ways)

  --> Compile Time Polymorphism (Method Overloading)
        * Same Method Name with Different Arguments

  --> Run Time Polymorphism (Method Overriding)
        * Same Method Name with Same Arguments
        * Static and Final Methods can not be overridden
*/
class CompileTimePolymorphism{
    int num1 = 10;
    int num2 = 30;
    int num3 = 20;
    int result = 0;

    void sum (){
        result = num1 + num2;
        System.out.println("Result is "+ result);
        System.out.println("This is 1st Method");
    }
    void sum (int x, int y){
        num1 = x;
        num2 = y;
        result = num1 + num2;
        System.out.println("Result is "+ result);
        System.out.println("This is 2nd Method");
    }
    void sum (int x, int y, int z){
        num1 = x;
        num2 = y;
        num3 = z;
        result = num1 + num2 + num3;
        System.out.println("Result is "+ result);
        System.out.println("This is 3rd Method");
    }
}

// RunTimePolymorphim
class AParent{
    void show(){
        System.out.println("This is Parent Class");
    }
}

class AChild extends AParent{
    @Override
    void show(){
        System.out.println("This is Child Class");
    }
}

public class AAPolymorphismDemo {
    public static void main(String[] args) {
        CompileTimePolymorphism obj = new CompileTimePolymorphism();
        obj.sum();
        obj.sum(24,25);
        obj.sum(22,28,29);

        AChild obj1 = new AChild();
        obj1.show();
    }
}