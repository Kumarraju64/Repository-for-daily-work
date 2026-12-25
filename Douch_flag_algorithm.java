package AA_practice;

public class Douch_flag_algorithm {
    static void main(String[] args) {
        int[] arr = {1,1,0,2,1,0,0,2,1,0,1,2,2,0,1,2};
        int n = arr.length;
        int lo=0, mid=0, hi=n-1;
        while(mid<=hi){
            if(arr[mid]==0){
                int temp=arr[mid];
                arr[mid]=arr[lo];
                arr[lo]=temp;
                lo++;
                mid++;
            }
            else if(arr[mid]==1) mid++;
            else{
                int temp=arr[mid];
                arr[mid]=arr[hi];
                arr[hi]=temp;
                hi--;
            }
        }
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
