/*
Multiple Inheritance can be achieved by the Interface
Types of Interface are
    --> Normal Interface -- more than 1 methods
    --> Functional Interface with Lambda Expression  -- 1 method
    --> Marker Interface (Serializable)  -- 0 abstract methods
    Default and static methods in Interface
 */

interface A{                            // In Interface every Methods are always Abstract Methods.
    int age = 24;                       // By default in interface it will be "static and final" and it is hidden.
    public abstract void prints();
    void show();                        // By default in interface it will be "public abstract" and it is hidden.
}

class Aa implements A{

    @Override
    public void prints() {
        System.out.println("This is prints Method");
    }

    @Override
    public void show() {
        System.out.println("This is show Method");
    }
}

public class AAInterfaceDemo{
    public static void main(String[] args) {
        Aa obj = new Aa();
        obj.show();
        obj.prints();
        System.out.println("Age : " + A.age);

        System.out.println("-------------------------------------------------------------");

        A obj1 = new Aa();  // we can also create the object by keeping the parent class container
        obj1.show();
        obj1.prints();
    }
}