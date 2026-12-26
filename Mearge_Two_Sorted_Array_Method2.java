package AA_practice;

public class Mearge_Two_Sorted_Array_Method2 {
    static void main(String[] args) {
        int [] a = {10,12,23,26,37,45,56,69};
        int [] b = {14,32,34,47,48,78,89};
        int[] c = new int[a.length+b.length];
        int i=a.length-1, j=b.length-1, k=i+j+1;

        while (i>=0 && j>=0){
            if(a[i]>=b[j]){
                c[k]=a[i];
                i--;
                k--;
            }
            else{
                c[k]=b[j];
                j--;
                k--;
            }
        }
        if(i<=0){
            while(j>=0){
                c[k]=b[j];
                k--;
                j--;
            }
        }

        if(j<=0){
            while(i>=0){
                c[k]=a[i];
                k--;
                i--;
            }
        }
        for(int ele : c){
            System.out.print(ele+" ");
        }
    }
}
