import java.util.*;

public class SumOfArrays {
    public static void main(String[] args) {
        System.out.print("Enter the total number of Elements which needed to be added : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int sum =0;
        for(int i = 0; i < n; i++){
            System.out.print("Enter the Element " + i + ": ");
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        System.out.println("The total value " + n + " of the Elements are : " + sum);
    }
}