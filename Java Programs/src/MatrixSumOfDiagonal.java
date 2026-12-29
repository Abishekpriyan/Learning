import java.util.Scanner;

public class MatrixSumOfDiagonal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the details for the Square Matrix");
        System.out.print("Enter the order of the Matrix : ");
        int row1 = sc.nextInt();
        int col1 = row1;
        int r1 = 0, r2 = 0;
        System.out.println("");

        int a[][] = new int[row1][col1];

        System.out.println("Enter the values of Matrix : ");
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

        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < row1; j++){

                if((i+j)==(row1-1)){
                    r2+=a[i][j];
                }

                if(i == j){
                    r1+=a[i][j];
                }

            }
        }

        System.out.println("The sum of The Primary Diagonal : " + r1);
        System.out.println("The sum of The Secondary Diagonal : " + r2);
    }
}