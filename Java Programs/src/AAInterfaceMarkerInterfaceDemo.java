interface Permission{

}

class NeedPer implements Permission{
    void show(){
        System.out.println("Hello Everyone");
    }
}

class NeedPer1 {
    void show1(){
        System.out.println("Hi! Hello Everyone");
    }
}

public class AAInterfaceMarkerInterfaceDemo {
    public static void main(String[] args) {
        NeedPer obj = new NeedPer();
        if (obj instanceof Permission){
            System.out.println("Permission Granted");
            obj.show();
        }
        else{
            System.out.println("Permission Denied");
        }

        System.out.println("------------------");

        NeedPer1 obj1 = new NeedPer1();
        if (obj1 instanceof Permission){
            System.out.println("Permission Granted");
            obj1.show1();
        }
        else{
            System.out.println("Permission Denied");
        }
    }
}
