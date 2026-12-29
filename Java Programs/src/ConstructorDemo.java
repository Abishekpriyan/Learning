class DCONS{
    int num1 = 10;
    int num2 = 20;
    int result;
    DCONS(int a,int b){
        System.out.println("This is a Parameterized Constructor.");
        num1 = a;
        num2 = b;
        result = num1 + num2;
        System.out.println("The Result is " + result);
    }
    void display(){
        System.out.println("Num1 : " + num1);
        System.out.println("Num2 : " + num2);
        System.out.println("Result : " + result);
    }
}

class PCONS{
    int num3 = 10;
    int num4 = 20;
    int result2;
    PCONS(){
        System.out.println("This is a Default Constructor.");
        result2 = num3 + num4;
        System.out.println("The Result is " + result2);
    }
    void display(){
        System.out.println("Num3 : " + num3);
        System.out.println("Num4 : " + num4);
        System.out.println("Result2 : " + result2);
    }
}

public class ConstructorDemo {
    public static void main(String[] args) {
        DCONS obj = new DCONS(20,30);
        obj.display();
        PCONS obj2 = new PCONS();
        obj2.display();
    }
}