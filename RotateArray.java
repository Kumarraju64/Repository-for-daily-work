package AA_practice;


import java.util.Arrays;

public class RotateArray {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6};
        int k = 3;
        int n = nums.length;
        // Create an extra array
        int[] temp = new int[n];
        // Rotate elements to the right
        for (int i = 0; i < n; i++) {
            temp[(i + k) % n] = nums[i];
        }
        for(int ele : temp){
            System.out.print(ele+" ");
        }
    }
}

