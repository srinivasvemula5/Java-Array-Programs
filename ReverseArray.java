package arrays;

import java.util.Scanner;

public class ReverseArray {
	 public static void main(String[] args) {
	    	System.out.print("enter size of array :");
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        int[] arr = new int[n];
	        System.out.print("enter elements of array :");

	        for(int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }
	        int[] rev=new int[n];
	        int j=0;
	        for(int i=arr.length-1;i>=0;i--) {
	        	rev[j]=arr[i];
	        	j++;
	        }
	        System.out.println("Reversed array:");
	        for(int i = 0; i < n; i++) {
	            System.out.print(rev[i] + " ");
	 }
	        sc.close();
	        
	 }
}