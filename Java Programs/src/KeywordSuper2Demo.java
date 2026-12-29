class AAParent{
    int a = 10;
    void display(){
        System.out.println("This is Parent Method");
    }
    void display1(){
        System.out.println("Parent class Method");
    }
}

class AAChild extends AAParent{
    int a = 20;
    void display(){
        super.display();
        System.out.println("This is Child Method Statement1");
        System.out.println();
        System.out.println("This is Child Method Statement2");
        super.display();
    }
    void display1(){
        System.out.println("Child Class Method");
    }
    void geta(){
        System.out.println("the value of a is " + a);
        System.out.println("the value of a is " + super.a);
    }
}

public class KeywordSuper2Demo {
    public static void main(String[] args) {
        AAChild obj = new AAChild();
        obj.display();
        System.out.println();
        obj.display1();
        System.out.println();
        obj.geta();
    }
}
