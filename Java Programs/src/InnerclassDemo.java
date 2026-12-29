class Outer{
    int age = 45;
    String name = "user";
    void maths(){
        System.out.println("age : " + age + "\n" + "name : " + name);
        System.out.println();
    }
    class Inner{
        int age1 = 78;
        String name1 = "user2";
        void science(){
            System.out.println("age : " + age1 + "\n" + "name : " + name1);
            System.out.println();
            System.out.println("age : " + age + "\n" + "name : " + name);
        }
    }
}

class Outer1{
    void Hi(){
        System.out.println("This is a statement from the outer class");
    }
    static class Inner1{
        void hello(){
            System.out.println("This is a statement from the inner static class");
        }
    }
}

class Outer2{
    private class Inner2{
        void hello2(){
            System.out.println("This a statement from inner private class");
        }
    }
    void GetAccess(){
        Inner2 in2 = new Inner2();
        in2.hello2();
    }
}

class Outer3{
    void methodClass(){
        int a = 1;
        int b = 5;
        int c = a+b;
        System.out.println("C : " + c);

        class Inner3{
            void innerMethod(){
                System.out.println("This is a Inner Method class Statement");
            }
        }
        Inner3 in3 = new Inner3();
        in3.innerMethod();
        System.out.println("This is a outer class statement");
        in3.innerMethod();
    }
}

public class InnerclassDemo {
    public static void main(String[] args) {
        Outer out = new Outer();
        Outer.Inner in = out.new Inner();
        System.out.println(out.age);
        System.out.println(out.name);
        out.maths();
        System.out.println(in.age1);
        System.out.println(in.name1);
        in.science();

        System.out.println("---------------------------------------------------");
        Outer1 out1 = new Outer1();
        Outer1.Inner1 in1 = new Outer1.Inner1();
        out1.Hi();
        in1.hello();

        System.out.println("---------------------------------------------------");
        Outer2 out2 = new Outer2();
        out2.GetAccess();

        System.out.println("---------------------------------------------------");
        Outer3 out3 = new Outer3();
        out3.methodClass();

    }
}
