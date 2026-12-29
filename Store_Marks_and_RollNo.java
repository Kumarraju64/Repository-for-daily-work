package AA_practice;

import java.util.Scanner;

public class Store_Marks_and_RollNo {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter arr Size");
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] arr = new int[m][n];
        System.out.println("Enter Roll NO and Marks");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
