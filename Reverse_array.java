package AA_practice;

public class Reverse_array {
    static void main(String[] args) {
        int [] arr = {10,20,30,40,50,60,70};
        int n = arr.length;
        for(int ele : arr){
            System.out.print(ele+" ");
        }
//        for(int i=0;i<n/2;i++){
//            int j=n-1-i;
//            int temp = arr[i];
//            arr[i]=arr[j];
//            arr[j]=temp;
//        }
        swap(arr);
        System.out.println();
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }

    public static void swap(int[] arr) {
        int i=0, j=arr.length-1;
        while (i<=j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }

}
