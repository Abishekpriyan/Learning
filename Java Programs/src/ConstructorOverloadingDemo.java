class CONSOVER{
    int a = 4;
    int b = 5;
    int c;
    CONSOVER(){
        System.out.println("This is a Default Constructor");
    }
    CONSOVER(int x,int y){
        System.out.println("This is the 1st Parameterized Constructor");
        a = x;
        b = y;
        c = a * b;
        System.out.println("The result is : " + c);
    }
    CONSOVER(int x){
        System.out.println("This is the 2nd Parameterized Constructor");
        a = x;
        c = a * a;
        System.out.println("The result is : " + c);
    }
}

public class ConstructorOverloadingDemo {
    public static void main(String[] args) {
        CONSOVER cons1 = new CONSOVER();
        CONSOVER cons2 = new CONSOVER(10, 5);
        CONSOVER cons3 = new CONSOVER(12);
    }
}