package AA_practice;

import java.util.Scanner;

public class Linear_Search {
    static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter a number");
        int x = sc.nextInt();

        System.out.println("Enter array size");
        int n = sc.nextInt();

        int [] arr = new int[n];
        System.out.println("Enter Array element");
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }

        boolean flag = false;
        for (int i = 0; i < n; i++) {
            if(arr[i]==x){
                flag=true;
                break;
            }
        }
        if(flag==true) System.out.println("Element fotund");

        else System.out.println("Element not found");
    }
}
