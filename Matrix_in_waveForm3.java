package AA_practice;

public class Matrix_in_waveForm3 {
    static void main(String[] args) {
        int [][] arr = {{1,2,3},{4,5,6},{7,8,9},{10,11,12}};
        int m = arr.length, n = arr[0].length;
        for (int i = 0; i < n; i++) {
            if(i%2==0){
                for (int j = 0; j < m; j++) {
                    System.out.print(arr[j][i]+" ");
                }
            }
            else{
                for(int j=m-1;j>=0;j--){
                    System.out.print(arr[j][i]+" ");
                }
            }
        }
    }
}
