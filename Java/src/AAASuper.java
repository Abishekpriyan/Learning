class A{
    public A(){
        System.out.println("In A");
    }
    public A(int x){
        System.out.println("In A with param " + x);
    }
}

class B extends A{
    
    public B(){
        System.out.println("In B");
    }

    public B(int x){
        super(5);
        // this();
        System.out.println("In B with param " + x);
    }
}

public class AAASuper {
    public static void main(String[] args) {
        B bob = new B(5);
    }
}
