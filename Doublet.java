package AA_practice;

public class Doublet {
    static void main(String[] args) {
        int [] arr = {2,5,7,4,8,3,1,0};
        int x=9;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i]+arr[j]==x)
                    System.out.println(arr[i]+" "+arr[j]);
            }
        }

    }
}
