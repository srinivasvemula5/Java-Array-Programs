package arrays;

class array{
	static int[] arraymethod() {
		int [] arr= {10,20,30,40};
		return arr;
	}
}

public class arrayprg1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr=array.arraymethod();
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}

	}

}
