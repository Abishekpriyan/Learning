import java.util.Scanner;

public class Pattern1Demo {
    public static void main(String[] args) {
        /*
           * * * * *
           * * * * *
           * * * * *
           * * * * *
           * * * * *
        */

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Rows and columns : ");
        int num = sc.nextInt();

        for (int i = 0; i < num; i++){
            for (int j = 0; j < num; j++){
                System.out.print("* ");
            }
            System.out.println("");
        }
    }
}
