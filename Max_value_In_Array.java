package AA_practice;

public class Max_value_In_Array {
    static void main(String[] args) {
        int [] arr = {3,98, 1,32, 76, 81, -23, 67,45};
        int n = arr.length;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            min = Math.min(arr[i],min);
        }
        System.out.println(min);
    }
}
