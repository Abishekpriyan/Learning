interface AB {
    void show();
    void display();
}

interface BC {
    void print();
    void display();
}

class S implements AB, BC {
    public void show() {
        System.out.println("Show");
    }
    
    public void display() {
        System.out.println("Display");
    }
    
    public void print() {
        System.out.println("Print");
    }
}

public class AAAInterface {
    public static void main(String[] args) {
        S obj = new S();
        obj.show();
        obj.display();
        obj.print();
    }
}
