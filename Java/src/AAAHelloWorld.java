class Calculator{
    public int add(int a ,int b){
        int c = a + b;
        System.out.println("Addition: " + c);
        return c;
    }
}

public class AAAHelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World !!");
        Calculator calc = new Calculator();
        int result = calc.add(8, 12);
        System.out.println("Result: " + result);
    }
}
