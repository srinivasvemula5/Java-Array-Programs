package arrays;

import java.util.Scanner;

public class SecondLargestElement {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of array :");
		int n=sc.nextInt();
		int [] arr= new int[n];
		
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int Largest=Integer.MIN_VALUE;
		int SecondLargest= Integer.MIN_VALUE;
		
		for(int i=0;i<n;i++) {
			if(arr[i]>Largest) {
				SecondLargest=Largest;
				Largest=arr[i];
				
			}
			else if(arr[i]>SecondLargest && arr[i]!=Largest) {
				SecondLargest=arr[i];
			}
		}
		System.out.print("second largest element is :"+SecondLargest);
		sc.close();
	}
	

}
