class AA {
    public void show() {
        System.out.println("In A Show");
    }
}

class BB extends AA {
    public void show() {
        System.out.println("In B Show");
    }
}

class CC extends AA {
    public void show() {
        System.out.println("In C Show");
    }
}

public class AAADynamicMethodDispatch {
    public static void main(String[] args) {
        AA obj = new AA();
        obj.show();
        
        obj = new BB();
        obj.show();
        
        obj = new CC();
        obj.show();
    }
    
}
