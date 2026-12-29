/*
Final(Variable, Method, Class)
Variable --> used to declare the value as a Constant.
Method --> cannot be overridden
Class --> cannot be inherited
*/

final class Keyword2A{
    void show(){
        System.out.println("This Final Class Cannot be inherited");
    }
}

class Keyword2{
    final void print(){
        System.out.println("Hello Everyone..");
    }
}

//class Keyword2B extends Keyword2A{    -- This Final Class (Keyword2A) Cannot be inherited
class Keyword2B extends Keyword2{
    void print1(){
//  void print(){  -- This Final method (Print) cannot perform overriding.
        System.out.println("This Final method cannot be overridden");
    }
}

public class KeywordFinalDemo {
    public static void main(String[] args) {

        Keyword2A obj1 = new Keyword2A();
        obj1.show();

        Keyword2B obj = new Keyword2B();
        obj.print1();
        obj.print();
    }
}