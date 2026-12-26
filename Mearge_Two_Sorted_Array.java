package AA_practice;

public class Mearge_Two_Sorted_Array {
    static void main(String[] args) {
        int [] a = {12,23,26,37,45,56,69};
        int [] b = {14,32,34,47,48,78,89};
        int[] c = new int[a.length+b.length];
        int i=0, j=0,k=0;
        while(i<a.length && j<b.length){
            if(a[i]<=b[j]){
                c[k]=a[i];
                i++;
            }
            else {
                c[k]=b[j];
                j++;
            }
            k++;
        }
        if(i==a.length){
            while(j<b.length){
                c[k]=b[j];
                j++;
                k++;
            }
        }
        if(j==b.length){
            while(i<a.length){
                c[k]=a[i];
                j++;
                k++;
            }
        }
        for(int ele : c){
            System.out.print(ele+" ");
        }
    }
}
