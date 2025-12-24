package arrays;

import java.util.Scanner;

public class FrequencyOfElements {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter size of array ");
		int n=sc.nextInt();
		int [] arr=new int[n];
		System.out.print("enter elements of array ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("enter the x ");
		int x=sc.nextInt();
		int count=0;
		for(int i=0;i<n;i++) {
			if(arr[i]==x) {
				count++;
			}
		}
		System.out.print("the frequency of "+x+" is "+count);
		sc.close();

	}

}
