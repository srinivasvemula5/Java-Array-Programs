package arrays;

import java.util.Scanner;

public class RightShiftArray {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of array :");
		int n=sc.nextInt();
		int [] arr= new int[n];
		
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int last=arr[n-1];
		for(int i=n-1;i>0;i--) {
			arr[i]=arr[i-1];
		}
		arr[0]=last;
		for(int i = 0; i < n; i++) {
            System.out.print(arr[i]+" ");
		}
		sc.close();
		
	}

}
