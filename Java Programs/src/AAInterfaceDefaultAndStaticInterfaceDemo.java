@FunctionalInterface
interface BA {
    default void printBA(){
        System.out.println("This is PrintBA Method");
    }
    void showBA();
}

class BAB implements BA{
    @Override
    public void showBA() {
        System.out.println("This is ShowBA Method");
    }
}

interface BB {
    static void printBB(){
        System.out.println("This is PrintBB Method");
    }
    static void showBB() {
        System.out.println("This is ShowBB Method");
    }
}

public class AAInterfaceDefaultAndStaticInterfaceDemo {
    public static void main(String[] args) {
        BAB obj = new BAB();
        obj.showBA();
        obj.printBA();

        BB.showBB();
        BB.printBB();
    }
}