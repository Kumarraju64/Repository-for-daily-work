package AA_practice;

public class Second_Maximum_ele {
    static void main(String[] args) {
        int [] arr = {3,98, 1,32, 76, 811, -23, 67,45};
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            max=Math.max(max,arr[i]);
        }
        int smax =Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if(arr[i]!=max){
                smax=Math.max(smax,arr[i]);
            }
        }
        System.out.println(max);
        System.out.println(smax);
    }
}
