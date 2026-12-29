import java.util.Scanner;

public class MatrixMulDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the details for the 1st Matrix");
        System.out.print("Enter the number of Rows : ");
        int row1 = sc.nextInt();
        System.out.print("Enter the number of Columns : ");
        int col1 = sc.nextInt();

        System.out.println("Enter the details for the 2nd Matrix");
        System.out.print("Enter the number of Rows : ");
        int row2 = sc.nextInt();
        System.out.print("Enter the number of Columns : ");
        int col2 = sc.nextInt();

        if(row2==col1){
            int a[][] = new int [row1][col1];
            int b[][] = new int [row2][col2];
            int c[][] = new int [row1][col2];

            System.out.println("Enter the values of Matrix A : ");
            for (int i =0; i < a.length; i++){
                for (int j = 0; j < a[i].length; j++){
                    System.out.print("Enter the Element for (" + i + ", " + j + ") : ");
                    a[i][j] = sc.nextInt();
                }
            }


            System.out.println("Enter the values of Matrix B : ");
            for (int i =0; i < b.length; i++){
                for (int j = 0; j < b[i].length; j++){
                    System.out.print("Enter the Element for (" + i + ", " + j + ") : ");
                    b[i][j] = sc.nextInt();
                }
            }

            System.out.println("The Resultant Matrix : ");
            for (int i =0; i < a.length; i++){
                for (int j = 0; j < b[i].length; j++){
                    for (int k = 0; k < a[i].length; k++){
                        c[i][j] = c[i][j] + (a[i][k]*b[k][j]);
                    }
                }
            }

            for (int i =0; i < c.length; i++){
                for (int j = 0; j < c[i].length; j++){
                    System.out.print(c[i][j] + " ");
                }
                System.out.println("");
            }
        }

        else {
            System.out.println("Enter a Valid Matrix.");
        }
    }
}
