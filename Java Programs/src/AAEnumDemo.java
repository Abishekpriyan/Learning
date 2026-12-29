/*
1. Enum (Group of named constants) basics
2. Comparing constants using if and else and switch
3. Enum Class
 */

enum Shapess{
    CIRCLE,SQUARE,RECTANGLE,TRIANGLE,CONE,CYLINDER;
        }

public class AAEnumDemo {
    public static void main(String[] args) {
        int a = 5;
        Shapess obj = Shapess.SQUARE;
        System.out.println(obj);

        Shapess obj1 = Shapess.CYLINDER;
        System.out.println(obj1.ordinal());
        Shapess[] obj2 = Shapess.values();
        for(Shapess val:obj2){
            System.out.println(val);
        }

        System.out.println("--------------------------------------------");

        if (obj==Shapess.CIRCLE){
            System.out.println("This is Circle");
        }
        else if (obj==Shapess.SQUARE){
            System.out.println("This is Square");
        }
        else if (obj==Shapess.RECTANGLE){
            System.out.println("This is Rectangle");
        }
        else if (obj==Shapess.TRIANGLE){
            System.out.println("This is Triangle");
        }
        else if (obj==Shapess.CONE){
            System.out.println("This is Cone");
        }
        else{
            System.out.println("This is Cylinder");
        }

        System.out.println("--------------------------------------------");

        switch (obj1){
            case CIRCLE:{
                System.out.println("This is Circle");
                break;
            }
            case SQUARE:{
                System.out.println("This is Square");
                break;
            }
            case RECTANGLE:{
                System.out.println("This is Rectangle");
                break;
            }
            case TRIANGLE:{
                System.out.println("This is Triangle");
                break;
            }
            case CONE:{
                System.out.println("This is Cone");
                break;
            }
            case CYLINDER:{
                System.out.println("This is Cylinder");
                break;
            }
            default:{
                System.out.println("This is Invalid");
                break;
            }
        }
    }
}
