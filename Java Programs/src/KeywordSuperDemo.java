/*
Super Keyword is used to access immediate parent class variables,
Methods and Constructors from the child class.

Note: Names of the Base Class and Derived Class variables,
      Methods and Constructors should be same.

      In Constructors the Super keyword will be present in that constructor itself as hidden.
*/

class Keyword3{
    public Keyword3(){
        //super();
        System.out.println("This is Parent class");
    }
    public Keyword3(int val){
        //super();
        System.out.println("This is Parent class with value " + val);
    }
}

class Keyword3A extends Keyword3{
    public Keyword3A(){
        super();
        System.out.println("This is Child class");
    }
    public Keyword3A(int num){
        super();
        System.out.println("This is Child class with value " + num);
    }
}

public class KeywordSuperDemo {
    public static void main(String[] args) {
        Keyword3A obj = new Keyword3A();
        Keyword3A obj1 = new Keyword3A(12);
        Keyword3 obj2 = new Keyword3(24);
    }
}
