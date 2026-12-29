class Inner4{
    void test(){
        System.out.println("This is a parent class test method");
    }
    void test1()
    {
        System.out.println("This is a parent class test1 method");
    }
    void test2(){
        System.out.println("This is a test2 method statement");
    }
}

class Inner5 extends Inner4{
    @Override
    void test(){
        System.out.println("This is a child class test method");
    }
}

public class InnerclassAnonymousInnerClassDemo {
    public static void main(String[] args) {
        Inner4 obj = new Inner5() {
            void test1() {
                System.out.println("This is a main class test1 method");
            }
            void test2() {
                System.out.println("This is a main class test2 method");
            }
        };
        obj.test();
        obj.test1();
        obj.test2();
    }
}