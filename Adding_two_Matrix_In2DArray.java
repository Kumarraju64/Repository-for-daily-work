package AA_practice;

public class Adding_two_Matrix_In2DArray {
    static void main(String[] args) {
        int[][] a = {{9,8,6},{7,4,3},{6,9,1}};
        int[][] b = {{4,3,7},{9,2,6},{3,0,5}};

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                b[i][j]=a[i][j]+b[i][j];
            }
        }
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                System.out.print(b[i][j]+" ");
            }
            System.out.println();
        }
    }
}
