package arrays;

import java.util.Scanner;

public class LeftShiftArray {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of array :");
		int n=sc.nextInt();
		int [] arr= new int[n];
		
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int first=arr[0];
		for(int i=0;i<n-1;i++) {
			arr[i]=arr[i+1];
		}
		arr[n-1]=first;
		for(int i = 0; i < n; i++) {
            System.out.print(arr[i]+" ");
		}
		sc.close();
		
	}


}
