package arrays;

import java.util.Scanner;

public class LinearSearch {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("enter size of array :");
		int n=sc.nextInt();
		int [] arr= new int[n];
		System.out.println("enter array elements :");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("enter the key : ");
		int key=sc.nextInt();
		boolean id=false;
		int index=-1;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==key) {
				id=true;
				index=i;
				System.out.println("number found at index :"+index);
			}
		}
		if(!id) {
			System.out.println("number not found :");
		}	
		sc.close();

	}

}
