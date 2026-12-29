/*
This keyword is used to tell the compiler that the particular
variable is a instance variable of that current particular class.
 */
class Keyword1{
    int num1;
    int num2;

    void getNum(int num1, int num2){
        this.num1 = num1;
        this.num2 = num2;
    }

    void display(){
        System.out.println("The Value of num1 is " + num1);
        System.out.println("The Value of num2 is " + num2);
    }
}

public class KeywordThisDemo {
    public static void main(String[] args) {
        Keyword1 obj = new Keyword1();
        obj.getNum(20,51);
        obj.display();
    }
}