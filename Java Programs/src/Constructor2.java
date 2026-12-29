class Sample {
    int rollno;
    int marks;
    Sample(int num, int score){
        System.out.println("This is Parameterized Constructor");
        rollno = num;
        marks = score;
        System.out.println(marks);
    }
}

class Constructor2 {
    public static void main(String[] args) {
        Sample obj = new Sample(43241,95);
        System.out.println("\n" +obj.rollno);
        System.out.println(obj.marks);
    }
}