import java.util.Scanner;

public class MatrixTransposeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the details for the 1st Matrix");
        System.out.print("Enter the number of Rows : ");
        int row1 = sc.nextInt();
        System.out.print("Enter the number of Columns : ");
        int col1 = sc.nextInt();
        System.out.println("");

        int a[][] = new int[row1][col1];
        int b[][] = new int[col1][row1];

        System.out.println("Enter the values of Matrix A : ");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print("Enter the Element for (" + i + ", " + j + ") : ");
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("");

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println("");
        }

        System.out.println("");

        System.out.println("The Resultant Matrix : ");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                b[j][i] = a[i][j];
            }
        }

        System.out.println("");

        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b[i].length; j++) {
                System.out.print(b[i][j] + " ");
            }
            System.out.println("");
        }
    }
}
