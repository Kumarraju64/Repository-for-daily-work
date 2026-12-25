package AA_practice;

public class Sort01Arrays {
    static void main(String[] args) {
        int[] arr ={1,0,1,1,0,1,0,0,1,0};
//        int i=0, j=arr.length-1;
//        while(i<j){
//            if(arr[i]==0) i++;
//            if(arr[j]==1) j--;
//            if(i>j) break;
//            if(arr[i]==1 && arr[j]==0){
//                arr[i]=0;
//                arr[j]=1;
//                i++;
//                j--;
//            }
//        }
        int noOfZeroes=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0) noOfZeroes++;
        }
        for(int i=0;i<arr.length;i++){
            if(i<noOfZeroes) arr[i]=0;
            else arr[i]=1;
        }
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
