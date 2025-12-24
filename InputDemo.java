package arrays;

import java.util.Scanner;

class InputDemo {
    public static void main(String[] args) {
    	System.out.print("enter size of array :");
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("enter elements of array :");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for(int i=0;i<n;i++) {
        	System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
