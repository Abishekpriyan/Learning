class ABCDEF{
    static String tname;
    static int const1;
    int age;
    int num;

    void show(){
        System.out.println("This is a Non Static Method");
        System.out.println("Teacher Name : " + tname + "\n" + "Age : " + age + "\n" + "Num : " + num);
        System.out.println("THe Constant : " + const1);
    }

    public static void print(){
        System.out.println("This is a Static Method");
        System.out.println("Teacher Name : " + tname);
    }

    static{
        System.out.println("This is a Static Block");
        const1 = 45;
        System.out.println("Teacher Name : " + tname);
        System.out.println(const1);
    }
}

public class KeywordStaticDemo {
    public static void main(String[] args) {
        ABCDEF obj = new ABCDEF();
        obj.tname = "Ravi";
        obj.num = 98;
        obj.age = 18;
        obj.show();


        ABCDEF obj1 = new ABCDEF();
        ABCDEF.tname = "Raja";
        obj1.age = 19;
        obj1.num = 91;
        obj1.show();

        System.out.println(obj1.tname);

        ABCDEF.print();

    }
}
