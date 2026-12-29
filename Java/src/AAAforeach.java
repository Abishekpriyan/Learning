class Student{
    int rollnum;
    int mark;
    String name;
}

public class AAAforeach {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "John";
        s1.rollnum = 1;
        s1.mark = 97;

        Student s2 = new Student();
        s2.name = "Jane";
        s2.rollnum = 2;
        s2.mark = 98;
        
        Student s3 = new Student();
        s3.name = "Bob";
        s3.rollnum = 3;
        s3.mark = 99;

        Student[] studentarray = new Student[3];
        studentarray[0] = s1;
        studentarray[1] = s2;
        studentarray[2] = s3;

        for (Student stud : studentarray){
            System.out.println(stud.rollnum + " - " + stud.name + " : " + stud.mark);
        }
    }
}