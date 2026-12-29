abstract class Abstract{
    public abstract void show();
}

class AbstractChild extends Abstract{
    public void show(){
        System.out.println("This is a normal abstract Method inside the abstract class.");
    }
}

abstract class Abstract1{
    public abstract void shows();
}

public class InnerclassAbstractAnonymousInnerClassDemo {
    public static void main(String[] args) {
        AbstractChild obj = new AbstractChild(); // we are using normal procedure to access the show()
        obj.show();

        Abstract1 obj1 = new Abstract1(){
            public void shows() {
                System.out.println("This is the method inside the anonymous inner class.");
            }   // we are using anonymous inner class to access the shows()
        };
        obj1.shows();
    }
}