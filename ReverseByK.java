package arrays;
import java.util.Scanner;
public class ReverseByK {
	static void reverse(int [] arr,int start,int end) {
		while(start<end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("enter size of array :");
		int n=sc.nextInt();
		System.out.print("enter the elements");
		int [] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("enter k value :");
		int k=sc.nextInt();
		k=k%n;
		reverse(arr,0,n-1);
		reverse(arr,0,k-1);
		reverse(arr,k,n-1);
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
		
		sc.close();
	}

}
