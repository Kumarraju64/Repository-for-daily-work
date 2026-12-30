package AA_practice;

public class Max_in_2D_Array {
    static void main(String[] args) {
        int[][] arr = {{8,11,6,23,13},{4,45,21,32,67},{24,39,87,14,61}};
        int max = Integer.MIN_VALUE;
        int m=arr.length;
        int n = arr[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                max=Math.max(arr[i][j],max);
            }
        }
        System.out.println(max);
    }
}
