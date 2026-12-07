package in.thiru.arrays;

public class Example23 {

	public static void main(String[] args) {

		int[] a = { 10, 30, 15, 36 };
		// 0 1 2 3

//		for (int i = a.length - 1; i >= 0; i--) {
//
//			System.out.println(a[i]);
//
//		}
		
		
		int start=a.length - 1;  //3
		int end=0;
		
		
		while(start >= end)
		{
			System.out.println(a[start]);
			start--;
		}

	}

}
