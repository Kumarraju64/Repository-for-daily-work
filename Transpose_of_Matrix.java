package AA_practice;

public class Transpose_of_Matrix {
    static void main(String[] args) {
        int[][] a = {{1,2,3},{4,5,6},{7,8,9}};
        int m = a.length;
        int n = a[0].length;
        int[][] b = new int[3][3];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        // Transpose
//        System.out.println();
//        for (int j = 0; j < n; j++) {
//            for (int i = 0; i < m; i++) {
//                System.out.print(a[i][j]+" ");
//            }
//            System.out.println();
//        }

        System.out.println();

        int[][] transpose = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transpose[i][j]=a[j][i];
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }
    }
}
