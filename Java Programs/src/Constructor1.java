class Sample1 {
    int rollno = 1233;
    int marks = 98;

    Sample1(){
        System.out.println("This is Default Constructor");
        System.out.println(marks);
        System.out.println(rollno);
    }
}

class Constructor1 {
    public static void main(String[] args) {
        Sample1 obj = new Sample1(); //The constructor is automatically called after creating the object.
    }
}