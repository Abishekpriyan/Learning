//@FunctionalInterface 
interface Draw{
    public void drawing();
}

public class AAALambdaExpression {
    public static void main(String[] args) {
        Draw d= () -> System.out.println("Drawing");
        d.drawing();
    }
}
