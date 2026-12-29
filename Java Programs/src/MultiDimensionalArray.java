import java.util.*;

public class MultiDimensionalArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the No of Rows : ");
        int row = sc.nextInt();
        System.out.print("Enter the No of Columns : ");
        int col = sc.nextInt();
        int arr[][] = new int[row][col];

        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr[i].length; j++){
                System.out.println("Enter the element for " + i + " , " + j + " : ");
                arr[i][j]= sc.nextInt();
            }
        }

        System.out.println("The Elements are ");

        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println("");
        }
    }
}