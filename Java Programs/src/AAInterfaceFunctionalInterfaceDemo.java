@FunctionalInterface
interface AB {
    void show();
}

interface AC {
    void printAC(int x, int y);
}

interface AD {
    void printAD(int a);
}

interface AE {
    int add(int b, int c);
}

public class AAInterfaceFunctionalInterfaceDemo {
    public static void main(String[] args) {

        AB obj = () -> System.out.println("This is a show method using lambda expression");
        obj.show();

        AC obj1 = (int x, int y) -> {
            System.out.println("This is a printAC method using lambda expression");
            System.out.println("The value of X is " + x);
            System.out.println("The value of Y is " + y);
        };
        obj1.printAC(20,26 );

        AD obj2 =  a -> {
            System.out.println("This is a printAD method using lambda expression");
            System.out.println("The value of A is " + a);
        };
        obj2.printAD(21);

        AE obj3 = (b,c) -> b+c;
        int res = obj3.add(12,23);
        System.out.println("The Results are : " + res);
        System.out.println("The Results are : " + obj3.add(12, 23));
    }
}