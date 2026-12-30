package AA_practice;

public class Sum_of_ele_in_2DArray {
    static void main(String[] args) {
        int[][] arr = {{8,11,6,23,13},{4,45,21,32,67},{24,39,87,12,61}};
        int sum=0;
        int n = arr.length;
        int m = arr[0].length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sum+=arr[i][j];
            }
        }
        System.out.println(sum);
    }
}
