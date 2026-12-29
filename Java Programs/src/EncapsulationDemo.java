
/* Encapsulation is the practice of bundling data (fields) and methods that operate on that
   data within a class, and restricting direct access to the data using access modifiers
   (typically private). Access is provided via getters/setters or behavior methods.          */

class Student {
    private int age;          // hidden data

    public void setAge(int a) {   // setter
        age = a;
    }

    public int getAge() {         // getter
        return age;
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        Student s = new Student();
        s.setAge(21);
        System.out.println("Age : " + s.getAge());
    }
}