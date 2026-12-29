import java.util.Scanner;

public class ThreeDimensionalArrayDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of Layers : ");
        int layer = sc.nextInt();
        System.out.print("Enter the number of Rows : ");
        int row = sc.nextInt();
        System.out.print("Enter the number of Columns : ");
        int col = sc.nextInt();

        int [][][] arr = new int [layer][row][col];

        for (int i = 0; i < layer; i++) {
            for (int j = 0; j < row; j++) {
                for (int k = 0; k < col; k++) {
                    System.out.print("Enter the Element of ( " + i + " , " + j + " , " + k +" ) : ");
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }

        System.out.println("\n" + "-------------------------------------------------------------------" + "\n" + "\t" + "\t" + "\t"+ "\t" + "\t" + "\t"+ "\t" +"3D Matrix" + "\n" + "-------------------------------------------------------------------" + "\n");

        for (int i = 0; i < layer; i++) {
            for (int j = 0; j < row; j++) {
                for (int k = 0; k < col; k++) {
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println("");
            }
            System.out.println("");
        }

        System.out.println("-------------------------------------------------------------------");

    }
}
