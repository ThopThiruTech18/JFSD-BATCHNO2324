package in.thiru.arrays;

import java.util.Arrays;

public class Example19 {

//	8] WAJP to print the numbers in ascending order without using predefined method.
//	[10,20,50,30,60,40]  -> 10,20,30,40,50,60
//	   1) By using the  predefined method
	public static void main(String[] args) {

		int[] array = {60,40,10,20,50,30}; 
		           //  0, 1   2  3  4  5
		
		
		Arrays.sort(array);
		//10,20,30,40,50,60
		// 0  1  2 3  4  5
		
//		for (int i : array) {
//			
//			System.out.println(i);
//			
//		}
		
		
		for (int i = array.length-1; i >= 0; i--) {
			System.out.println(array[i]);
			
		}

	}

}
