import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Number of row for 1st Matrix: ");
        int row = sc.nextInt();
        System.out.print("Enter the Number of col for 1st Matrix: ");
        int col = sc.nextInt();

        System.out.print("Enter the Number of row for 2nd Matrix: ");
        int row1 = sc.nextInt();
        System.out.print("Enter the Number of col for 2nd Matrix: ");
        int col1 = sc.nextInt();

        int a[][] = new int [row][col];
        int b[][] = new int [row1][col1];
        int c[][] = new int [row][col1];

        if (col==row1){
            System.out.println("Enter the Values for Matrix 1");

            for (int i = 0; i < a.length; i++){
                for (int j = 0; j < a[i].length; j++){
                    System.out.print("Enter the Value of ( "+ i + " ," + j + " ) : ");
                    a[i][j] = sc.nextInt();
                    System.out.println("");
                }
            }

            System.out.println("Enter the Values for Matrix 2");

            for (int i = 0; i < b.length; i++){
                for (int j = 0; j < b[i].length; j++){
                    System.out.print("Enter the Value of ( "+ i + " ," + j + " ) : ");
                    b[i][j] = sc.nextInt();
                    System.out.println("");
                }
            }

            System.out.println("The Resultant Matrix: ");

            for (int i = 0; i < c.length; i++){
                for (int j = 0; j < c[i].length; j++){
                    for (int k = 0; k < c.length; k++){
                        c[i][j] = c[i][j] + (a[i][k] * b [k][i]);
                        System.out.println(c[i][j] + " ");
                    }
                }
            }

            for (int i = 0; i < c.length; i++){
                for (int j = 0; j < c[i].length; j++){
                        System.out.println(c[i][j] + " ");
                }
                System.out.println("");
            }
        }

        else{
            System.out.println("Enter the row and column of the two matrixes Properly");
        }
    }
}