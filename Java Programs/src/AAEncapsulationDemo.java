/*
Getters and Setters
Binding a Data Members and Methods into a single entity
 */
class Demo1{
    private int age = 22;
    private int marks = 98;

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
    public int getMarks() {
        return marks;
    }
}

public class AAEncapsulationDemo {
    public static void main(String[] args) {
        Demo1 obj = new Demo1();
        System.out.println(obj.getAge());
        obj.setAge(25);
        System.out.println(obj.getAge());

        System.out.println(obj.getMarks());
        obj.setMarks(99);
        System.out.println(obj.getMarks());
    }
}
