import java.util.Scanner;

public class PrintingElementsOfMatrixUsingForEach {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Total Elements of the Matrix : ");
        int row1 = sc.nextInt();
        int a[] = new int[row1];

        System.out.println("Enter the Elements of Matrix : ");
        for (int i = 0; i < a.length; i++) {
                System.out.print("Enter the Element " + i + " : ");
                a[i] = sc.nextInt();
            }

        for(int value:a){
            System.out.print(value + " ");
        }

        System.out.println("\n" + "-------------------------------------------"+ "\n");

        System.out.println("Enter the details for the Square Matrix");
        System.out.print("Enter the order of the Matrix : ");
        int row2 = sc.nextInt();
        int col2 = row2;
        int r1 = 0, r2 = 0;
        System.out.println("");

        int b[][] = new int[row2][col2];

        System.out.println("Enter the values of Matrix : ");
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b[i].length; j++) {
                System.out.print("Enter the Element for (" + i + ", " + j + ") : ");
                b[i][j] = sc.nextInt();
            }
        }

        for(int value[]: b){
            for(int res: value){
                System.out.print(res + " ");
            }
            System.out.println("");
        }
    }
}
